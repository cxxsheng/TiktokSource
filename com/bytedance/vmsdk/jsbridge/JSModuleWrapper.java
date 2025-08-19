package com.bytedance.vmsdk.jsbridge;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vmsdk.jsbridge.utils.JavaOnlyArray;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;

/* loaded from: classes46.dex */
public class JSModuleWrapper {
    public final JSModule mModule;
    public final String mName;
    public final ArrayList<MethodDescriptor> mDescriptors = new ArrayList<>();
    public final ArrayList<AttributeDescriptor> mAttributeDescriptors = new ArrayList<>();

    public JSModule getModule() {
        return this.mModule;
    }

    public String getName() {
        return this.mName;
    }

    public Collection<AttributeDescriptor> getAttributeDescriptor() {
        if (this.mAttributeDescriptors.isEmpty()) {
            try {
                findAttributes();
            } catch (RuntimeException e) {
                CatcherTrace.reportThrowable(e, "c.b.vms.j.JSModuleWrapper", "getAttributeDescriptor", "java/lang/RuntimeException", ProfileManager.VERSION);
            }
        }
        return this.mAttributeDescriptors;
    }

    public Collection<MethodDescriptor> getMethodDescriptors() {
        if (this.mDescriptors.isEmpty()) {
            try {
                findMethods();
            } catch (RuntimeException e) {
                CatcherTrace.reportThrowable(e, "c.b.vms.j.JSModuleWrapper", "getMethodDescriptors", "java/lang/RuntimeException", ProfileManager.VERSION);
            }
        }
        return this.mDescriptors;
    }

    private void findAttributes() {
        HashSet hashSet = new HashSet();
        for (Field field : this.mModule.getClass().getDeclaredFields()) {
            if (field.getAnnotation(JSAttribute.class) != null) {
                String name = field.getName();
                if (!hashSet.contains(name)) {
                    hashSet.add(name);
                    AttributeDescriptor attributeDescriptor = new AttributeDescriptor();
                    attributeDescriptor.name = name;
                    JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
                    attributeDescriptor.value = javaOnlyArray;
                    try {
                        javaOnlyArray.add(field.get(this.mModule));
                    } catch (IllegalAccessException e) {
                        CatcherTrace.reportThrowable(e, "c.b.vms.j.JSModuleWrapper", "findAttributes", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                    }
                    this.mAttributeDescriptors.add(attributeDescriptor);
                } else {
                    throw new IllegalArgumentException(O.C("Java Module ", getName(), " attribute name already registered: ", name));
                }
            }
        }
    }

    private void findMethods() throws SecurityException {
        HashSet hashSet = new HashSet();
        for (Method method : this.mModule.getClass().getDeclaredMethods()) {
            if (method.getAnnotation(JSMethod.class) != null) {
                String name = method.getName();
                if (!hashSet.contains(name)) {
                    hashSet.add(name);
                    MethodDescriptor methodDescriptor = new MethodDescriptor();
                    JSMethodWrapper jSMethodWrapper = new JSMethodWrapper(method);
                    methodDescriptor.name = name;
                    methodDescriptor.signature = jSMethodWrapper.getSignature();
                    methodDescriptor.method = method;
                    this.mDescriptors.add(methodDescriptor);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Java Module ");
                    sb.append(getName());
                    sb.append(" method name already registered: ");
                    sb.append(name);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
            }
        }
    }

    public JSModuleWrapper(String str, JSModule jSModule) {
        this.mName = str;
        this.mModule = jSModule;
    }
}
