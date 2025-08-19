package com.ss.android.ugc.aweme.wavepublish.edit;

import X.AbstractC753930Tb2;
import X.C0R93;
import X.C0T41;
import X.C0T42;
import X.C0T50;
import X.C0TEQ;
import X.C0TGA;
import X.C0TGI;
import X.C0TGY;
import X.C545560LLb;
import X.C748090TGa;
import X.C748100TGb;
import X.C771520U8d;
import X.InterfaceC744940T3x;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemeApi;
import com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemeModel;
import com.ss.android.ugc.aweme.wavepublish.CreateAwemeTask;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class WaveEditAwemeTask extends AbstractC753930Tb2 {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(740));

    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) throws Throwable {
        String str;
        Object next;
        Object next2;
        Object next3;
        Object next4;
        EditAwemeModel editAwemeModel;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            str = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C748090TGa) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C748090TGa)) {
            next = null;
        }
        C748090TGa c748090TGa = (C748090TGa) next;
        Iterator<T> it2 = args.LIZ.iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 instanceof C748100TGb) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (!(next2 instanceof C748100TGb)) {
            next2 = null;
        }
        C748100TGb c748100TGb = (C748100TGb) next2;
        Iterator<T> it3 = args.LIZ.iterator();
        while (true) {
            if (it3.hasNext()) {
                next3 = it3.next();
                if (next3 instanceof C0TGI) {
                    break;
                }
            } else {
                next3 = null;
                break;
            }
        }
        if (!(next3 instanceof C0TGI)) {
            next3 = null;
        }
        C0TGI c0tgi = (C0TGI) next3;
        Iterator<T> it4 = args.LIZ.iterator();
        while (true) {
            if (it4.hasNext()) {
                next4 = it4.next();
                if (next4 instanceof C0TGY) {
                    break;
                }
            } else {
                next4 = null;
                break;
            }
        }
        if (!(next4 instanceof C0TGY)) {
            next4 = null;
        }
        C0TGY c0tgy = (C0TGY) next4;
        Iterator<T> it5 = args.LIZ.iterator();
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            Object next5 = it5.next();
            if (next5 instanceof C0T41) {
                if (next5 != null) {
                    VideoPublishEditModel videoPublishEditModel = ((C0T41) next5).LIZ;
                    Iterator<T> it6 = args.LIZ.iterator();
                    while (true) {
                        if (!it6.hasNext()) {
                            break;
                        }
                        Object next6 = it6.next();
                        if (next6 instanceof C0T50) {
                            if (next6 != null) {
                                Serializable editAwemeModel2 = ((C0T50) next6).LIZ.getEditAwemeModel();
                                if (editAwemeModel2 instanceof EditAwemeModel) {
                                    editAwemeModel = (EditAwemeModel) editAwemeModel2;
                                } else {
                                    editAwemeModel = null;
                                }
                                LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
                                InterfaceC744940T3x interfaceC744940T3xLIZ = new C0TEQ(videoPublishEditModel).LIZ();
                                if (c748100TGb != null) {
                                    str2 = c748100TGb.LIZ;
                                } else {
                                    str2 = null;
                                }
                                if (c748090TGa != null) {
                                    str3 = c748090TGa.LIZ;
                                } else {
                                    str3 = null;
                                }
                                if (c0tgy != null) {
                                    str = c0tgy.LIZ;
                                }
                                C0TGA.LIZLLL(linkedHashMap, interfaceC744940T3xLIZ, editAwemeModel, str2, str3, str, c0tgi, null);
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
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wa.edi.wav1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                    C545560LLb c545560LLb2 = C545560LLb.LIZJ;
                                    StringBuilder sb2 = new StringBuilder("WaveEditAwemeTask task failed with exception: ");
                                    sb2.append(e.getMessage());
                                    sb2.append(" + e=");
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                    sb2.append(Unit.INSTANCE);
                                    c545560LLb2.LJIIJ(sb2.toString());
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
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.EditModelContainer");
    }
}
