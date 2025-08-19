package com.lynx.jsbridge;

import X.C972800bJT;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.jsbridge.jsi.ILynxJSIObject;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.PiperData;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.WritableArray;
import com.lynx.react.bridge.WritableMap;
import com.lynx.tasm.base.Assertions;
import com.lynx.tasm.base.LLog;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;

/* loaded from: classes46.dex */
public class LynxModuleWrapper {
    public final LynxModule mModule;
    public final String mName;
    public final ArrayList<MethodDescriptor> mDescriptors = new ArrayList<>();
    public final ArrayList<AttributeDescriptor> mAttributeDescriptors = new ArrayList<>();

    public LynxModule getModule() {
        return this.mModule;
    }

    public String getName() {
        return this.mName;
    }

    public void destroy() {
        LynxModule lynxModule = this.mModule;
        if (lynxModule != null) {
            lynxModule.destroy();
        }
    }

    public Collection<AttributeDescriptor> getAttributeDescriptor() {
        if (this.mAttributeDescriptors.isEmpty()) {
            try {
                findAttributes();
            } catch (RuntimeException e) {
                LLog.e("LynxModuleWrapper", e.toString());
            }
        }
        return this.mAttributeDescriptors;
    }

    public Collection<MethodDescriptor> getMethodDescriptors() {
        if (this.mDescriptors.isEmpty()) {
            try {
                findMethods();
            } catch (RuntimeException e) {
                LLog.e("LynxModuleWrapper", e.toString());
            }
        }
        return this.mDescriptors;
    }

    private void findAttributes() {
        HashSet hashSet = new HashSet();
        for (Field field : this.mModule.getClass().getDeclaredFields()) {
            if (field.getAnnotation(LynxAttribute.class) != null) {
                String name = field.getName();
                if (!hashSet.contains(name)) {
                    hashSet.add(name);
                    JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
                    try {
                        javaOnlyArray.add(field.get(this.mModule));
                    } catch (IllegalAccessException e) {
                        LLog.e("LynxModuleWrapper", e.toString());
                    }
                    this.mAttributeDescriptors.add(new AttributeDescriptor(name, javaOnlyArray));
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Java Module ");
                    sb.append(getName());
                    sb.append(" attribute name already registered: ");
                    sb.append(name);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
            }
        }
    }

    private void findMethods() throws SecurityException {
        boolean z;
        HashSet hashSet = new HashSet();
        for (Method method : this.mModule.getClass().getDeclaredMethods()) {
            if (method.getAnnotation(LynxMethod.class) != null) {
                String name = method.getName();
                if (!hashSet.contains(name)) {
                    hashSet.add(name);
                    MethodDescriptor methodDescriptor = new MethodDescriptor();
                    C972800bJT c972800bJT = new C972800bJT(method);
                    methodDescriptor.name = name;
                    if (!c972800bJT.LIZIZ) {
                        int i = 1;
                        c972800bJT.LIZIZ = true;
                        Class[] clsArr = c972800bJT.LIZ;
                        StringBuilder sb = new StringBuilder(clsArr.length + 2);
                        Class<?> returnType = method.getReturnType();
                        char cLIZ = C972800bJT.LIZ(returnType);
                        if (cLIZ == 0) {
                            if (returnType == Void.TYPE) {
                                cLIZ = 'v';
                            } else if (returnType == WritableMap.class) {
                                cLIZ = 'M';
                            } else if (returnType == WritableArray.class) {
                                cLIZ = 'A';
                            } else if (returnType == byte[].class) {
                                cLIZ = 'a';
                            } else if (returnType == PiperData.class) {
                                cLIZ = 'J';
                            } else if (returnType == ILynxJSIObject.class) {
                                cLIZ = 'O';
                            } else {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("Got unknown return class: ");
                                sb2.append(returnType.getSimpleName());
                                throw new RuntimeException(StringBuilderCache.release(sb2));
                            }
                        }
                        sb.append(cLIZ);
                        sb.append('.');
                        int i2 = 0;
                        while (i2 < clsArr.length) {
                            Class cls = clsArr[i2];
                            if (cls == Promise.class) {
                                if (i2 == clsArr.length - i) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                Assertions.assertCondition(z, "Promise must be used as last parameter only");
                            }
                            char cLIZ2 = C972800bJT.LIZ(cls);
                            if (cLIZ2 == 0) {
                                if (cls == Callback.class) {
                                    cLIZ2 = 'X';
                                } else if (cls == Promise.class) {
                                    cLIZ2 = 'P';
                                } else if (cls == ReadableMap.class) {
                                    cLIZ2 = 'M';
                                } else if (cls == ReadableArray.class) {
                                    cLIZ2 = 'A';
                                } else if (cls == Dynamic.class) {
                                    cLIZ2 = 'Y';
                                } else if (cls == byte[].class) {
                                    cLIZ2 = 'a';
                                } else {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("Got unknown param class: ");
                                    sb3.append(cls.getSimpleName());
                                    throw new RuntimeException(StringBuilderCache.release(sb3));
                                }
                            }
                            sb.append(cLIZ2);
                            i2++;
                            i = 1;
                        }
                        c972800bJT.LIZJ = sb.toString();
                    }
                    String str = c972800bJT.LIZJ;
                    Assertions.assertNotNull(str);
                    methodDescriptor.signature = str;
                    methodDescriptor.method = method;
                    this.mDescriptors.add(methodDescriptor);
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("Java Module ");
                    sb4.append(getName());
                    sb4.append(" method name already registered: ");
                    sb4.append(name);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb4));
                }
            }
        }
    }

    public LynxModuleWrapper(String str, LynxModule lynxModule) {
        this.mName = str;
        this.mModule = lynxModule;
    }
}
