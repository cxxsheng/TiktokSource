package com.ss.android.ugc.aweme.wavepublish.infini.tasks.common;

import X.AbstractC753930Tb2;
import X.C0R93;
import X.C0T42;
import X.C0T50;
import X.C0TEQ;
import X.C0TGA;
import X.C0TGI;
import X.C0TGL;
import X.C0TGW;
import X.C0TGX;
import X.C0TGY;
import X.C0TGZ;
import X.C545560LLb;
import X.C744950T3y;
import X.C747260TCv;
import X.C751810TUi;
import X.C771520U8d;
import X.InterfaceC744940T3x;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.UploadData;
import com.ss.android.ugc.aweme.shortvideo.model.VideoCreation;
import com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemeApi;
import com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemeModel;
import com.ss.android.ugc.aweme.shortvideo.util.PublishClipsParamsBuilder;
import com.ss.android.ugc.aweme.wavepublish.CreateAwemeTask;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes11.dex */
public final class InfiniEditAwemeTask extends AbstractC753930Tb2 {
    public final Lazy a;

    public InfiniEditAwemeTask() {
        new C751810TUi("InfiniEditAwemeTask");
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(822));
    }

    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) throws Throwable {
        String videoId;
        Object next;
        Object next2;
        Object next3;
        Object next4;
        Object next5;
        EditAwemeModel editAwemeModel;
        String str;
        String str2;
        String str3;
        C0TGI c0tgi;
        VideoCreation videoCreation;
        UploadData.Video videoLIZJ;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            videoId = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C747260TCv) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C747260TCv)) {
            next = null;
        }
        C747260TCv c747260TCv = (C747260TCv) next;
        Iterator<T> it2 = args.LIZ.iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 instanceof C0TGX) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (!(next2 instanceof C0TGX)) {
            next2 = null;
        }
        C0TGX c0tgx = (C0TGX) next2;
        if (c0tgx == null) {
            if (c747260TCv != null) {
                c0tgx = (C0TGX) c747260TCv.LIZ(C0TGX.class);
            } else {
                c0tgx = null;
            }
        }
        Iterator<T> it3 = args.LIZ.iterator();
        while (true) {
            if (it3.hasNext()) {
                next3 = it3.next();
                if (next3 instanceof C0TGZ) {
                    break;
                }
            } else {
                next3 = null;
                break;
            }
        }
        if (!(next3 instanceof C0TGZ)) {
            next3 = null;
        }
        C0TGZ c0tgz = (C0TGZ) next3;
        if (c0tgz == null) {
            if (c747260TCv != null) {
                c0tgz = (C0TGZ) c747260TCv.LIZ(C0TGZ.class);
            } else {
                c0tgz = null;
            }
        }
        Iterator<T> it4 = args.LIZ.iterator();
        while (true) {
            if (it4.hasNext()) {
                next4 = it4.next();
                if (next4 instanceof C0TGW) {
                    break;
                }
            } else {
                next4 = null;
                break;
            }
        }
        if (!(next4 instanceof C0TGW)) {
            next4 = null;
        }
        C0TGW c0tgw = (C0TGW) next4;
        if (c0tgw == null) {
            if (c747260TCv != null) {
                c0tgw = (C0TGW) c747260TCv.LIZ(C0TGW.class);
            } else {
                c0tgw = null;
            }
        }
        Iterator<T> it5 = args.LIZ.iterator();
        while (true) {
            if (it5.hasNext()) {
                next5 = it5.next();
                if (next5 instanceof C0TGY) {
                    break;
                }
            } else {
                next5 = null;
                break;
            }
        }
        if (!(next5 instanceof C0TGY)) {
            next5 = null;
        }
        C0TGY c0tgy = (C0TGY) next5;
        if (c0tgy == null) {
            if (c747260TCv != null) {
                c0tgy = (C0TGY) c747260TCv.LIZ(C0TGY.class);
            } else {
                c0tgy = null;
            }
        }
        Iterator<T> it6 = args.LIZ.iterator();
        while (true) {
            if (!it6.hasNext()) {
                break;
            }
            Object next6 = it6.next();
            if (next6 instanceof C744950T3y) {
                if (next6 != null) {
                    CreationData creationData = ((C744950T3y) next6).LIZ;
                    Iterator<T> it7 = args.LIZ.iterator();
                    while (true) {
                        if (!it7.hasNext()) {
                            break;
                        }
                        Object next7 = it7.next();
                        if (next7 instanceof C0T50) {
                            if (next7 != null) {
                                Serializable editAwemeModel2 = ((C0T50) next7).LIZ.getEditAwemeModel();
                                if (editAwemeModel2 instanceof EditAwemeModel) {
                                    editAwemeModel = (EditAwemeModel) editAwemeModel2;
                                } else {
                                    editAwemeModel = null;
                                }
                                LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
                                boolean Z = CreationReviewerExtKt.Z(creationData);
                                InterfaceC744940T3x interfaceC744940T3xLIZ = new C0TEQ(creationData).LIZ();
                                if (c0tgz != null) {
                                    str = c0tgz.LIZ;
                                } else {
                                    str = null;
                                }
                                if (c0tgx != null) {
                                    str2 = c0tgx.LIZ;
                                } else {
                                    str2 = null;
                                }
                                if (c0tgy != null) {
                                    str3 = c0tgy.LIZ;
                                } else {
                                    str3 = null;
                                }
                                if (c0tgw == null) {
                                    c0tgi = null;
                                } else {
                                    c0tgi = new C0TGI(c0tgw.LIZ, c0tgw.LIZIZ, c0tgw.LIZJ);
                                }
                                if (Z) {
                                    videoCreation = new VideoCreation();
                                    if (CreationReviewerExtKt.j(creationData)) {
                                        Intrinsics.checkNotNullParameter(creationData, "creationData");
                                        videoCreation.slidesModel = PublishClipsParamsBuilder.CreateAweme.LIZ.LIZIZ(creationData);
                                    } else if (!CreationReviewerExtKt.LLLLLLZ(creationData) && !CreationReviewerExtKt.LLZZZZ(creationData) && !CreationReviewerExtKt.k0(creationData)) {
                                        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
                                        if (infiniPackData != null && (videoLIZJ = C0TGL.LIZJ(infiniPackData)) != null) {
                                            videoId = videoLIZJ.getVideoId();
                                        }
                                        videoCreation.LJJZZIII(videoId);
                                    } else {
                                        videoCreation.imageGroupModel = SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(creationData.getEditorData().getPackData()), AFLambdaS375S0000000_18.get$arr$(344)));
                                    }
                                } else {
                                    videoCreation = null;
                                }
                                C0TGA.LIZLLL(linkedHashMap, interfaceC744940T3xLIZ, editAwemeModel, str, str2, str3, c0tgi, videoCreation);
                                try {
                                    SsResponse<CreateAwemeResponse> ssResponseExecute = ((EditAwemeApi) this.a.getValue()).editAweme(linkedHashMap).execute();
                                    if (ssResponseExecute != null && ssResponseExecute.isSuccessful()) {
                                        C545560LLb.LIZJ.LJIIJ("WaveEditAwemeTask task success");
                                        ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(ssResponseExecute.body(), false);
                                        return;
                                    }
                                    C545560LLb c545560LLb = C545560LLb.LIZJ;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("WaveEditAwemeTask taskfailed ");
                                    sb.append(ssResponseExecute.errorBody());
                                    c545560LLb.LJIIJ(StringBuilderCache.release(sb));
                                    CreateAwemeTask.NullExecuteError nullExecuteError = new CreateAwemeTask.NullExecuteError();
                                    ((WaveNode.StartNodeCallback) nodeCallback).LIZJ(nullExecuteError.getErrorCode(), nullExecuteError);
                                    return;
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wa.inf.tas.com.inf133", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                    C545560LLb c545560LLb2 = C545560LLb.LIZJ;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("WaveEditAwemeTask task failed with exception: ");
                                    sb2.append(e.getMessage());
                                    sb2.append(" + e=");
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                    sb2.append(Unit.INSTANCE);
                                    c545560LLb2.LJIIJ(StringBuilderCache.release(sb2));
                                    ((WaveNode.StartNodeCallback) nodeCallback).LIZJ(C771520U8d.LIZIZ("edit_aweme", e), e);
                                    return;
                                }
                            }
                        }
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.PublishModelContainer");
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.CreationDataContainer");
    }
}
