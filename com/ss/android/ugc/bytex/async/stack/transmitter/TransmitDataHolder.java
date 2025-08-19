package com.ss.android.ugc.bytex.async.stack.transmitter;

import com.ss.android.ugc.bytex.async.stack.ConfigCenter;
import com.ss.android.ugc.bytex.async.stack.transmitter2.CustomNode;
import com.ss.android.ugc.bytex.async.stack.transmitter2.SceneNode;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class TransmitDataHolder {
    public static final TransmitDataHolder INSTANCE = new TransmitDataHolder();

    @JvmStatic
    public static final AsyncContext getCurrentContext() {
        if (ConfigCenter.enableNodeMode) {
            return AsyncContextManager.INSTANCE.getNodeContext();
        }
        return AsyncContextManager.INSTANCE.getContext();
    }

    @JvmStatic
    public static final Pair<Integer, Integer> getMsgObjCount() {
        AsyncContextManager asyncContextManager = AsyncContextManager.INSTANCE;
        return new Pair<>(Integer.valueOf(asyncContextManager.getMsgObjNullCount().get()), Integer.valueOf(asyncContextManager.getMsgObjNonNullCount().get()));
    }

    @JvmStatic
    public static final void restore() {
        if (!ConfigCenter.enable) {
            return;
        }
        AsyncContextManager.restore();
        if (ConfigCenter.testMode()) {
            AsyncContextManager.restoreLegacy();
        }
    }

    @JvmStatic
    public static final boolean transmitNode(AsyncContext asyncContext) {
        if (!ConfigCenter.enable) {
            return false;
        }
        return AsyncContextManager.addNodeContext(asyncContext);
    }

    @JvmStatic
    public static final List<AsyncContext> getListNode(String str) {
        if (!ConfigCenter.enable) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (AsyncContext asyncContextCapture = AsyncContextManager.capture(); asyncContextCapture != null; asyncContextCapture = asyncContextCapture.findPreContext()) {
            if (Intrinsics.areEqual(asyncContextCapture.getKey(), str)) {
                arrayList.add(asyncContextCapture);
            }
        }
        return arrayList;
    }

    @JvmStatic
    public static final Object getFarthest(String str) {
        Object obj = null;
        if (!ConfigCenter.enable) {
            return null;
        }
        if (ConfigCenter.enableNodeMode && !ConfigCenter.enableTestMode) {
            AsyncContext farthestNode = getFarthestNode(str);
            if (farthestNode instanceof AsyncContextLegacy) {
                return farthestNode.getData(str);
            }
            if (Intrinsics.areEqual(str, "scene_info")) {
                if (!(farthestNode instanceof SceneNode)) {
                    farthestNode = null;
                }
                SceneNode sceneNode = (SceneNode) farthestNode;
                if (sceneNode != null) {
                    return sceneNode.getValue();
                }
            } else {
                if (!(farthestNode instanceof CustomNode)) {
                    farthestNode = null;
                }
                CustomNode customNode = (CustomNode) farthestNode;
                if (customNode != null) {
                    return customNode.getValue();
                }
            }
            return null;
        }
        AsyncContext context = AsyncContextManager.INSTANCE.getContext();
        if (context != null) {
            do {
                Object data = context.getData(str);
                if (data != null) {
                    obj = data;
                }
                context = context.findPreContext();
            } while (context != null);
        }
        return obj;
    }

    @JvmStatic
    public static final AsyncContext getFarthestNode(String str) {
        AsyncContextLegacy asyncContextLegacy = null;
        if (!ConfigCenter.enable) {
            return null;
        }
        AsyncContext nodeContext = AsyncContextManager.INSTANCE.getNodeContext();
        AsyncContext asyncContext = null;
        while (nodeContext != null) {
            while (true) {
                if (Intrinsics.areEqual(nodeContext.getKey(), str)) {
                    asyncContext = nodeContext;
                } else if (nodeContext instanceof AsyncContextLegacy) {
                    asyncContextLegacy = (AsyncContextLegacy) nodeContext;
                }
                AsyncContext otherThreadPreNode = nodeContext.getOtherThreadPreNode();
                if (otherThreadPreNode != null) {
                    nodeContext = otherThreadPreNode;
                }
            }
            nodeContext = nodeContext.getThisThreadPreNode();
        }
        if (asyncContextLegacy != null) {
            do {
                if (asyncContextLegacy.getData(str) != null) {
                    asyncContext = asyncContextLegacy;
                }
                AsyncContextLegacy otherThreadPreContext = asyncContextLegacy.getOtherThreadPreContext();
                if (otherThreadPreContext == null) {
                    otherThreadPreContext = asyncContextLegacy.getPreContext();
                }
                asyncContextLegacy = otherThreadPreContext;
            } while (asyncContextLegacy != null);
        }
        return asyncContext;
    }

    @JvmStatic
    public static final Object getNearby(String str) {
        if (!ConfigCenter.enable) {
            return null;
        }
        if (ConfigCenter.enableNodeMode && !ConfigCenter.enableTestMode) {
            AsyncContext nearbyNode = getNearbyNode(str);
            if (nearbyNode instanceof AsyncContextLegacy) {
                return nearbyNode.getData(str);
            }
            if (Intrinsics.areEqual(str, "scene_info")) {
                if (!(nearbyNode instanceof SceneNode)) {
                    nearbyNode = null;
                }
                SceneNode sceneNode = (SceneNode) nearbyNode;
                if (sceneNode != null) {
                    return sceneNode.getValue();
                }
            } else {
                if (!(nearbyNode instanceof CustomNode)) {
                    nearbyNode = null;
                }
                CustomNode customNode = (CustomNode) nearbyNode;
                if (customNode != null) {
                    return customNode.getValue();
                }
            }
            return null;
        }
        AsyncContext context = AsyncContextManager.INSTANCE.getContext();
        if (context != null) {
            do {
                Object data = context.getData(str);
                if (data != null) {
                    return data;
                }
                context = context.findPreContext();
            } while (context != null);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0040, code lost:
    
        r2 = r2.getThisThreadPreNode();
     */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext getNearbyNode(java.lang.String r4) {
        /*
            boolean r0 = com.ss.android.ugc.bytex.async.stack.ConfigCenter.enable
            r3 = 0
            if (r0 != 0) goto L6
            return r3
        L6:
            com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextManager r0 = com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextManager.INSTANCE
            com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext r2 = r0.getNodeContext()
            r1 = r3
        Ld:
            if (r2 != 0) goto L26
            if (r1 == 0) goto L45
        L11:
            java.lang.Object r0 = r1.getData(r4)
            if (r0 == 0) goto L18
            return r1
        L18:
            com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextLegacy r0 = r1.getOtherThreadPreContext()
            if (r0 != 0) goto L22
            com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextLegacy r0 = r1.getPreContext()
        L22:
            r1 = r0
            if (r1 == 0) goto L45
            goto L11
        L26:
            java.lang.String r0 = r2.getKey()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto L31
            return r2
        L31:
            boolean r0 = r2 instanceof com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextLegacy
            if (r0 == 0) goto L38
            r1 = r2
            com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextLegacy r1 = (com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextLegacy) r1
        L38:
            com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext r0 = r2.getOtherThreadPreNode()
            if (r0 == 0) goto L40
            r2 = r0
            goto L26
        L40:
            com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext r2 = r2.getThisThreadPreNode()
            goto Ld
        L45:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.bytex.async.stack.transmitter.TransmitDataHolder.getNearbyNode(java.lang.String):com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext");
    }

    @JvmStatic
    public static final List<Object> getList(String str) {
        ArrayList arrayList = null;
        if (!ConfigCenter.enable) {
            return null;
        }
        if (ConfigCenter.enableNodeMode && !ConfigCenter.enableTestMode) {
            List<AsyncContext> listNode = getListNode(str);
            if (Intrinsics.areEqual(str, "scene_info")) {
                if (listNode != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : listNode) {
                        if (obj instanceof SceneNode) {
                            arrayList2.add(obj);
                        }
                    }
                    arrayList = new ArrayList();
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        Serializable value = ((SceneNode) it.next()).getValue();
                        if (value != null) {
                            arrayList.add(value);
                        }
                    }
                }
            } else if (listNode != null) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : listNode) {
                    if (obj2 instanceof CustomNode) {
                        arrayList3.add(obj2);
                    }
                }
                arrayList = new ArrayList();
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    Serializable value2 = ((CustomNode) it2.next()).getValue();
                    if (value2 != null) {
                        arrayList.add(value2);
                    }
                }
            }
            return arrayList;
        }
        AsyncContext asyncContextCapture = AsyncContextManager.capture();
        if (asyncContextCapture != null) {
            arrayList = new ArrayList();
            do {
                Object data = asyncContextCapture.getData(str);
                if (data != null) {
                    arrayList.add(data);
                }
                asyncContextCapture = asyncContextCapture.findPreContext();
            } while (asyncContextCapture != null);
        }
        return arrayList;
    }

    @JvmStatic
    public static final boolean transmit(String str, Serializable serializable) {
        if (!ConfigCenter.enable) {
            return false;
        }
        if (ConfigCenter.enableNodeMode && ConfigCenter.enableTestMode) {
            boolean zAddNodeContext = AsyncContextManager.addNodeContext(new CustomNode(str, serializable));
            AsyncContextLegacy asyncContextLegacy = new AsyncContextLegacy();
            asyncContextLegacy.addData(str, serializable);
            boolean zAddContext = AsyncContextManager.addContext(asyncContextLegacy);
            if (!zAddNodeContext && !zAddContext) {
                return false;
            }
            return true;
        }
        if (ConfigCenter.enableNodeMode) {
            if (Intrinsics.areEqual(str, "scene_info")) {
                return AsyncContextManager.addNodeContext(new SceneNode(str, serializable));
            }
            return AsyncContextManager.addNodeContext(new CustomNode(str, serializable));
        }
        AsyncContextLegacy asyncContextLegacy2 = new AsyncContextLegacy();
        asyncContextLegacy2.addData(str, serializable);
        return AsyncContextManager.addContext(asyncContextLegacy2);
    }
}
