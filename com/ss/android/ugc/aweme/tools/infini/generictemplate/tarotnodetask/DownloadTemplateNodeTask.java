package com.ss.android.ugc.aweme.tools.infini.generictemplate.tarotnodetask;

import X.C0R93;
import X.C0REJ;
import X.C0T42;
import X.C1875800ynv;
import X.InterfaceC1876150yoU;
import X.InterfaceC771310U7i;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creationkit.jni.NPError;
import com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback;
import com.bytedance.creationkit.jni.NPPreset;
import com.bytedance.creationkit.jni.ResourcePriorityStrategy;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.tarotnodetask.DownloadTemplateNodeTask;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DownloadTemplateNodeTask extends C0REJ {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(703));
    public InterfaceC771310U7i b;

    @Override // X.C0REJ
    public final void LIZLLL(C0T42 args) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(args, "args");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next == null || (next instanceof InterfaceC771310U7i)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof InterfaceC771310U7i) {
            obj = next;
        }
        this.b = (InterfaceC771310U7i) obj;
    }

    @Override // X.C0REJ, X.AbstractC753930Tb2
    public final void LIZJ(final C0T42 args, C0R93 nodeCallback) {
        Object obj;
        Object next;
        final List arrayList;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        super.LIZJ(args, nodeCallback);
        try {
            Iterator<T> it = args.LIZ.iterator();
            while (true) {
                obj = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof C1875800ynv) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof C1875800ynv) {
                obj = next;
            }
            C1875800ynv c1875800ynv = (C1875800ynv) obj;
            if (c1875800ynv == null || (arrayList = c1875800ynv.LIZ) == null) {
                arrayList = new ArrayList();
            }
            if (arrayList.isEmpty()) {
                ((WaveNode.StartNodeCallback) nodeCallback).LIZJ(-5, new Exception("recommend list fetch data is empty"));
                return;
            }
            ((InterfaceC1876150yoU) this.a.getValue()).LJ(new GenericTemplate((CKGenericTemplateModel) CollectionsKt___CollectionsKt.first(arrayList)));
            final WaveNode.StartNodeCallback startNodeCallback = (WaveNode.StartNodeCallback) nodeCallback;
            ((InterfaceC1876150yoU) this.a.getValue()).LJIIIIZZ(new GenericTemplate((CKGenericTemplateModel) CollectionsKt___CollectionsKt.first(arrayList)), ResourcePriorityStrategy.InsertFrontAndPauseRunning, new NPGenericTemplatePresetProcessCallback() { // from class: X.0yo3
                @Override // com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback
                public final void onFailure(NPError nPError) {
                    String msg;
                    super.onFailure(nPError);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("download fail msg : ");
                    if (nPError != null) {
                        msg = nPError.getMsg();
                    } else {
                        msg = null;
                    }
                    sb.append(msg);
                    C318720CUp c318720CUp = new C318720CUp(StringBuilderCache.release(sb), 1);
                    startNodeCallback.LIZJ(c318720CUp.LIZ, new Exception(c318720CUp.LIZIZ));
                }

                @Override // com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback
                public final void onSuccess(NPPreset nPPreset) {
                    Object obj2;
                    Object next2;
                    List arrayList2;
                    super.onSuccess(nPPreset);
                    Iterator<T> it2 = args.LIZ.iterator();
                    while (true) {
                        obj2 = null;
                        if (it2.hasNext()) {
                            next2 = it2.next();
                            if (next2 instanceof C1875800ynv) {
                                break;
                            }
                        } else {
                            next2 = null;
                            break;
                        }
                    }
                    if (next2 instanceof C1875800ynv) {
                        obj2 = next2;
                    }
                    C1875800ynv c1875800ynv2 = (C1875800ynv) obj2;
                    if (c1875800ynv2 == null || (arrayList2 = c1875800ynv2.LIZIZ) == null) {
                        arrayList2 = new ArrayList();
                    }
                    DownloadTemplateNodeTask downloadTemplateNodeTask = this;
                    CKGenericTemplateModel cKGenericTemplateModel = (CKGenericTemplateModel) CollectionsKt___CollectionsKt.first((List) arrayList);
                    if (cKGenericTemplateModel != null) {
                        InterfaceC771310U7i interfaceC771310U7i = downloadTemplateNodeTask.b;
                        if (interfaceC771310U7i != null) {
                            interfaceC771310U7i.LIZLLL(new C740270Su6(cKGenericTemplateModel, arrayList2));
                        }
                    } else {
                        downloadTemplateNodeTask.getClass();
                    }
                    startNodeCallback.LIZIZ(new C1875890yo4((CKGenericTemplateModel) CollectionsKt___CollectionsKt.first((List) arrayList), 1), false);
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.gen13.tarotnodetask.DownloadTemplateNodeTask", "ru", "java/lang/Exception", ProfileManager.VERSION);
            ((WaveNode.StartNodeCallback) nodeCallback).LIZJ(-5, new Exception("recommend list fetch data is empty"));
        }
    }
}
