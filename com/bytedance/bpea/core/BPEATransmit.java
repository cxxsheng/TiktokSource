package com.bytedance.bpea.core;

import X.C1248870iUk;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.basics.CertProviderManagerKt;
import com.ss.android.ugc.bytex.async.stack.ConfigCenter;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContextLegacy;
import com.ss.android.ugc.bytex.async.stack.transmitter.TransmitDataHolder;
import com.ss.android.ugc.bytex.async.stack.transmitter2.CustomNode;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmStatic;

/* loaded from: classes21.dex */
public final class BPEATransmit {
    public static final C1248870iUk Companion = new C1248870iUk();
    public static boolean enable;

    @JvmStatic
    public static final Cert getNearbyCert() {
        Companion.getClass();
        return C1248870iUk.LIZ();
    }

    @JvmStatic
    public static final boolean transmitCert(Cert cert) {
        Companion.getClass();
        return C1248870iUk.LIZIZ(cert);
    }

    @JvmStatic
    public static final void restore() {
        Companion.getClass();
        if (enable) {
            TransmitDataHolder.restore();
        }
    }

    @JvmStatic
    public static final Cert getFarthestCert() {
        Companion.getClass();
        Object obj = null;
        if (!enable) {
            return null;
        }
        if (ConfigCenter.enableNodeMode) {
            AsyncContext farthestNode = TransmitDataHolder.getFarthestNode("bpea_cert");
            if (farthestNode instanceof AsyncContextLegacy) {
                Object data = farthestNode.getData("bpea_cert");
                if (data instanceof Cert) {
                    obj = data;
                }
                return (Cert) obj;
            }
            if (!(farthestNode instanceof BPEANode)) {
                farthestNode = null;
            }
            BPEANode bPEANode = (BPEANode) farthestNode;
            if (bPEANode == null) {
                return null;
            }
            return bPEANode.getCert();
        }
        Object farthest = TransmitDataHolder.getFarthest("bpea_cert");
        if (farthest instanceof Cert) {
            obj = farthest;
        }
        return (Cert) obj;
    }

    @JvmStatic
    public static final Cert getFarthestCertByNode() {
        Companion.getClass();
        Serializable serializable = null;
        if (!enable) {
            return null;
        }
        AsyncContext farthestNode = TransmitDataHolder.getFarthestNode("bpea_cert");
        if (!(farthestNode instanceof CustomNode)) {
            farthestNode = null;
        }
        CustomNode customNode = (CustomNode) farthestNode;
        if (customNode == null) {
            return null;
        }
        Serializable value = customNode.getValue();
        if (value instanceof Cert) {
            serializable = value;
        }
        return (Cert) serializable;
    }

    @JvmStatic
    public static final Cert getNearbyCertByNode() {
        Companion.getClass();
        Serializable serializable = null;
        if (!enable) {
            return null;
        }
        AsyncContext nearbyNode = TransmitDataHolder.getNearbyNode("bpea_cert");
        if (!(nearbyNode instanceof CustomNode)) {
            nearbyNode = null;
        }
        CustomNode customNode = (CustomNode) nearbyNode;
        if (customNode == null) {
            return null;
        }
        Serializable value = customNode.getValue();
        if (value instanceof Cert) {
            serializable = value;
        }
        return (Cert) serializable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List<com.bytedance.bpea.basics.Cert>] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.ArrayList] */
    @JvmStatic
    public static final List<Cert> getCertList() {
        ?? list;
        Companion.getClass();
        if (enable) {
            if (ConfigCenter.enableNodeMode) {
                List<AsyncContext> listNode = TransmitDataHolder.getListNode("bpea_cert");
                if (listNode != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listNode) {
                        if (obj instanceof BPEANode) {
                            arrayList.add(obj);
                        }
                    }
                    list = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        list.add(((BPEANode) it.next()).getCert());
                    }
                }
            } else {
                list = TransmitDataHolder.getList("bpea_cert");
                if (!(list instanceof List)) {
                    return null;
                }
            }
            return list;
        }
        return null;
    }

    @JvmStatic
    public static final List<Cert> getCertListByNode() {
        List<AsyncContext> listNode;
        Companion.getClass();
        ArrayList arrayList = null;
        if (enable && (listNode = TransmitDataHolder.getListNode("bpea_cert")) != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listNode) {
                if (obj instanceof CustomNode) {
                    arrayList2.add(obj);
                }
            }
            arrayList = new ArrayList();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                Serializable value = ((CustomNode) it.next()).getValue();
                if ((value instanceof Cert) && value != null) {
                    arrayList.add(value);
                }
            }
        }
        return arrayList;
    }

    @JvmStatic
    public static final void enableBPEATransmit(boolean z) {
        Companion.getClass();
        enable = z;
    }

    @JvmStatic
    public static final boolean transmitTokenInfo(String str, String str2) {
        Companion.getClass();
        if (!enable) {
            return false;
        }
        return C1248870iUk.LIZIZ(CertProviderManagerKt.findCert(str, str2));
    }
}
