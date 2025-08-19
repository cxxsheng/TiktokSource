package com.relax.relaxui;

import X.C2272351DqA;
import X.InterfaceC2292221Eh7;
import X.RunnableC2292031Ego;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxUIOwner;
import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.utils.UIThreadUtils;
import com.relax.relaxui.events.EventProxy;
import com.relax.relaxui.value.JavaOnlyMap;
import com.relax.util.LynxUIParamAdapter;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes46.dex */
public class UIProxy {
    public InterfaceC2292221Eh7 LIZIZ;
    public final LynxUIOwner LIZJ;
    public final LynxContext LJI;
    public final HashSet<Integer> LIZLLL = new HashSet<>();
    public final HashMap<Integer, String> LJ = new HashMap<>();
    public final HashSet<Integer> LJFF = new HashSet<>();
    public long LIZ = nativeCreateUIProxy(this);

    private native long nativeCreateUIProxy(Object obj);

    public int getNodeIdByPosition(int i, int i2) {
        return 0;
    }

    public native void nativeInvokeUIMethodCallback(long j, long j2, int i, Object obj);

    public void takeScreenShoot() {
    }

    private void onNativeProxyDestroyed() {
        this.LIZ = 0L;
    }

    public void destroyAllNode() {
        this.LIZLLL.clear();
        this.LIZJ.destroy();
        this.LJFF.clear();
    }

    public void layoutDidFinish() {
        Iterator<Integer> it = this.LJFF.iterator();
        while (it.hasNext()) {
            this.LIZJ.onNodeReady(it.next().intValue());
        }
        this.LIZJ.onLayoutFinish(0, 0L);
        this.LJFF.clear();
        this.LIZJ.onTasmFinish(0L);
    }

    public void updateKeyFrames(ReadableMap readableMap) {
        this.LJI.setKeyframes(readableMap);
    }

    public int indexOf(int i) {
        LynxBaseUI parentBaseUI;
        LynxBaseUI node = this.LIZJ.getNode(i);
        if (node == null || (parentBaseUI = node.getParentBaseUI()) == null) {
            return -1;
        }
        return parentBaseUI.getIndex(node);
    }

    public UIProxy(LynxUIOwner lynxUIOwner, LynxContext lynxContext) {
        this.LIZJ = lynxUIOwner;
        this.LJI = lynxContext;
    }

    public void destroyNode(int i, int i2) {
        if (this.LIZLLL.contains(Integer.valueOf(i2))) {
            this.LIZLLL.remove(Integer.valueOf(i2));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("skip virtual node add id: ");
            sb.append(i2);
            LLog.d("UIProxy", StringBuilderCache.release(sb));
            return;
        }
        this.LIZJ.destroy(i, i2);
    }

    public void removeChild(int i, int i2) {
        if (this.LIZLLL.contains(Integer.valueOf(i2))) {
            this.LIZLLL.remove(Integer.valueOf(i2));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("skip virtual node add id: ");
            sb.append(i2);
            LLog.d("UIProxy", StringBuilderCache.release(sb));
            return;
        }
        this.LIZJ.remove(i, i2);
        this.LJFF.add(Integer.valueOf(i));
        this.LJFF.remove(Integer.valueOf(i2));
    }

    public void setEvents(int i, String str) {
        LynxBaseUI node = this.LIZJ.getNode(i);
        if (node != null) {
            if (node.getEvents() == null) {
                node.setEvents(new HashMap());
            }
            HashMap<String, String> map = LynxUIParamAdapter.LIZIZ;
            if (map.containsKey(str)) {
                String str2 = map.get(str);
                InterfaceC2292221Eh7 interfaceC2292221Eh7 = this.LIZIZ;
                if (interfaceC2292221Eh7 != null) {
                    EventProxy eventProxy = (EventProxy) interfaceC2292221Eh7;
                    eventProxy.getClass();
                    if ("uiappear".equals(str)) {
                        eventProxy.LIZIZ.add(Integer.valueOf(i));
                    } else if ("uidisappear".equals(str)) {
                        eventProxy.LIZJ.add(Integer.valueOf(i));
                    }
                }
                node.getEvents().put(str2, new C2272351DqA(str2));
            }
            node.getEvents().put(str, new C2272351DqA(str));
            node.setEvents(node.getEvents());
            node.onPropsUpdated();
        }
        this.LJFF.add(Integer.valueOf(i));
    }

    public void updateStyleAndAttr(int i, ReadableMap readableMap) {
        ReadableMap readableMap2 = readableMap;
        if (this.LIZLLL.contains(Integer.valueOf(i))) {
            return;
        }
        String str = this.LJ.get(Integer.valueOf(i));
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str) && readableMap2 != null && readableMap2.size() != 0) {
            ReadableArray array = readableMap2.getArray("filter");
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            if (array != null && array.size() > 0) {
                ReadableArray array2 = array.getArray(0);
                JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
                Iterator<Object> it = array2.asArrayList().iterator();
                while (it.hasNext()) {
                    javaOnlyArray.add(it.next());
                }
                javaOnlyArray.add(0);
                javaOnlyMap.putAll(readableMap2.asHashMap());
                javaOnlyMap.put("filter", javaOnlyArray);
                readableMap2 = javaOnlyMap;
            }
            if (str.equals("x-input-ng")) {
                JavaOnlyMap javaOnlyMapFrom = JavaOnlyMap.from(readableMap2.asHashMap());
                javaOnlyMapFrom.put("type", readableMap2.getString("keyboard-type"));
                long j = readableMap2.getLong("caret-color", -1L);
                if (j >= 0) {
                    String hexString = Long.toHexString(j);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(hexString.substring(2));
                    sb.append(hexString.substring(0, 2));
                    javaOnlyMapFrom.put("caret-color", StringBuilderCache.release(sb));
                }
                javaOnlyMapFrom.put("show-soft-input-onfocus", Boolean.valueOf(readableMap2.getBoolean("show-soft-input-on-focus", false)));
                readableMap2 = javaOnlyMapFrom;
            }
        }
        this.LIZJ.updateProperties(i, false, new StylesDiffMap(readableMap2, null), null, null);
        this.LJFF.add(Integer.valueOf(i));
    }

    public void addChild(int i, int i2, int i3) {
        if (this.LIZLLL.contains(Integer.valueOf(i2))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("skip virtual node add id: ");
            sb.append(i2);
            LLog.d("UIProxy", StringBuilderCache.release(sb));
            return;
        }
        this.LIZJ.insert(i, i2, i3);
        this.LJFF.add(Integer.valueOf(i));
        this.LJFF.add(Integer.valueOf(i2));
    }

    public boolean createUINode(int i, String str, ReadableMap readableMap) {
        JavaOnlyMap javaOnlyMapFrom;
        JavaOnlyMap javaOnlyMapFrom2;
        ReadableMap readableMap2 = readableMap;
        if ((this.LIZJ.getTagInfo(str) & 2) > 0) {
            this.LIZLLL.add(Integer.valueOf(i));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("skip virtual node create for tag: ");
            sb.append(str);
            LLog.d("UIProxy", StringBuilderCache.release(sb));
            return false;
        }
        String strLIZIZ = LynxUIParamAdapter.LIZIZ(str);
        this.LJ.put(Integer.valueOf(i), strLIZIZ);
        LynxUIOwner lynxUIOwner = this.LIZJ;
        ReadableMap readableMap3 = readableMap2;
        if (!TextUtils.isEmpty(str)) {
            if (str.equals("scroll-view")) {
                if (readableMap2 == null) {
                    javaOnlyMapFrom2 = new JavaOnlyMap();
                } else {
                    javaOnlyMapFrom2 = JavaOnlyMap.from(readableMap2.asHashMap());
                }
                javaOnlyMapFrom2.put("enable-new-nested", Boolean.TRUE);
                readableMap3 = javaOnlyMapFrom2;
            } else {
                readableMap3 = readableMap2;
                if (str.equals("x-refresh-view")) {
                    if (readableMap2 == null) {
                        javaOnlyMapFrom = new JavaOnlyMap();
                    } else {
                        javaOnlyMapFrom = JavaOnlyMap.from(readableMap2.asHashMap());
                    }
                    javaOnlyMapFrom.put("detect-scrollchild", Boolean.TRUE);
                    javaOnlyMapFrom.put("setting-flag", 1);
                    readableMap3 = javaOnlyMapFrom;
                }
            }
        }
        lynxUIOwner.createView(i, strLIZIZ, readableMap3, null, null, false, 0, null);
        this.LJFF.add(Integer.valueOf(i));
        return true;
    }

    public void invokeUIMethod(int i, String str, ReadableMap readableMap, long j) {
        UIThreadUtils.runOnUiThreadImmediately(new RunnableC2292031Ego(this, j, i, str, readableMap));
    }

    public void updateLayoutResult(int i, float f, float f2, float f3, float f4, float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4, float[] fArr5, float f5) {
        if (this.LIZLLL.contains(Integer.valueOf(i))) {
            return;
        }
        this.LIZJ.updateLayout(i, (int) f, (int) f2, (int) f3, (int) f4, (int) fArr[0], (int) fArr[2], (int) fArr[1], (int) fArr[3], (int) fArr2[0], (int) fArr2[2], (int) fArr2[1], (int) fArr2[3], (int) fArr3[0], (int) fArr3[2], (int) fArr3[1], (int) fArr3[3], null, fArr5, f5, 0);
        this.LJFF.add(Integer.valueOf(i));
    }
}
