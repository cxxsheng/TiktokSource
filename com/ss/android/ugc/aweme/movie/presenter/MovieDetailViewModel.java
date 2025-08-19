package com.ss.android.ugc.aweme.movie.presenter;

import X.C1342130kvA;
import X.C2244551CmQ;
import X.C423120Gbj;
import X.C432540Gqv;
import X.C433060Grl;
import X.InterfaceC432970Grc;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.param.FollowShotDetailParam;
import com.ss.android.ugc.aweme.shortvideo.model.MvModel;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.LogPb;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS36S0010000_28;
import kotlin.jvm.internal.ALambdaS79S1000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MovieDetailViewModel extends JediViewModel<MovieDetailState> implements InterfaceC432970Grc {
    public Boolean a;
    public FollowShotDetailParam b;
    public C1342130kvA c;
    public int d;
    public boolean e;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 425));

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new MovieDetailState(null, null, null, null, null, null, null);
    }

    public final void gl1() {
        setState(AFLambdaS386S0000000_28.get$arr$(89));
    }

    public final void Yk1(String jumpUrl) {
        Intrinsics.checkNotNullParameter(jumpUrl, "jumpUrl");
        setState(new ALambdaS79S1000000_28(jumpUrl, 5));
    }

    public final void cl1(C1342130kvA model) {
        Intrinsics.checkNotNullParameter(model, "model");
        setState(new ALambdaS912S0100000_28(model, 246));
    }

    public final void dl1(AiPortraitModelListResponse aiPortraitModelListResponse) {
        setState(new ALambdaS912S0100000_28(aiPortraitModelListResponse, 247));
    }

    public final void el1(C433060Grl c433060Grl) {
        setState(new ALambdaS912S0100000_28(c433060Grl, 248));
    }

    public final void fl1(boolean z) {
        setState(new ALambdaS36S0010000_28(z, 1));
    }

    @Override // X.InterfaceC432970Grc
    public final void u30(Exception e) {
        String strLIZ;
        boolean zLIZIZ;
        Intrinsics.checkNotNullParameter(e, "e");
        C1342130kvA c1342130kvA = this.c;
        if (c1342130kvA != null) {
            C432540Gqv.LIZJ(c1342130kvA);
            cl1(c1342130kvA);
        }
        setState(AFLambdaS386S0000000_28.get$arr$(88));
        C1342130kvA c1342130kvA2 = this.c;
        if (c1342130kvA2 == null || (strLIZ = C432540Gqv.LIZ(c1342130kvA2)) == null) {
            strLIZ = "";
        }
        int i = this.d;
        C1342130kvA c1342130kvA3 = this.c;
        if (c1342130kvA3 != null) {
            zLIZIZ = C432540Gqv.LIZIZ(c1342130kvA3);
        } else {
            zLIZIZ = false;
        }
        al1(false, -1, strLIZ, e.getMessage(), "", i, zLIZIZ);
    }

    public final void Zk1(C1342130kvA model) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(model, "model");
        this.c = model;
        MvModel mvModelLIZIZ = model.LIZIZ();
        if (mvModelLIZIZ != null) {
            mvModelLIZIZ.setCollected(!mvModelLIZIZ.isCollected());
            C2244551CmQ c2244551CmQ = (C2244551CmQ) this.f.getValue();
            Object[] objArr = new Object[4];
            String mvId = mvModelLIZIZ.getMvId();
            if (mvId != null) {
                lValueOf = Long.valueOf(Long.parseLong(mvId));
            } else {
                lValueOf = null;
            }
            objArr[0] = lValueOf;
            objArr[1] = Integer.valueOf(this.d);
            objArr[2] = Boolean.valueOf(mvModelLIZIZ.isCollected());
            objArr[3] = Boolean.FALSE;
            c2244551CmQ.sendRequest(objArr);
        } else {
            TemplateResponseItem templateResponseItemLIZLLL = model.LIZLLL();
            if (templateResponseItemLIZLLL != null) {
                templateResponseItemLIZLLL.setCollected(!templateResponseItemLIZLLL.isCollected());
                ((C2244551CmQ) this.f.getValue()).sendRequest(Long.valueOf(templateResponseItemLIZLLL.getId()), Integer.valueOf(this.d), Boolean.valueOf(templateResponseItemLIZLLL.isCollected()), Boolean.valueOf(model.LJ()));
            }
        }
        setState(new ALambdaS912S0100000_28(model, 245));
    }

    @Override // X.InterfaceC432970Grc
    public final void oU(C423120Gbj collectResult) {
        String strLIZ;
        String strLIZ2;
        Intrinsics.checkNotNullParameter(collectResult, "collectResult");
        boolean zLIZIZ = false;
        String str = "";
        String imprId = null;
        if (collectResult.LIZJ() != 0) {
            C1342130kvA c1342130kvA = this.c;
            if (c1342130kvA != null && (strLIZ2 = C432540Gqv.LIZ(c1342130kvA)) != null) {
                str = strLIZ2;
            }
            int i = this.d;
            C1342130kvA c1342130kvA2 = this.c;
            if (c1342130kvA2 != null) {
                zLIZIZ = C432540Gqv.LIZIZ(c1342130kvA2);
            }
            Integer numValueOf = Integer.valueOf(collectResult.LIZJ());
            String strLIZLLL = collectResult.LIZLLL();
            LogPb logPbLIZIZ = collectResult.LIZIZ();
            if (logPbLIZIZ != null) {
                imprId = logPbLIZIZ.getImprId();
            }
            al1(false, numValueOf, str, strLIZLLL, imprId, i, zLIZIZ);
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), collectResult.LIZLLL()).show();
            C1342130kvA c1342130kvA3 = this.c;
            if (c1342130kvA3 != null) {
                C432540Gqv.LIZJ(c1342130kvA3);
                cl1(c1342130kvA3);
            }
            setState(AFLambdaS386S0000000_28.get$arr$(88));
            return;
        }
        C1342130kvA c1342130kvA4 = this.c;
        if (c1342130kvA4 != null && (strLIZ = C432540Gqv.LIZ(c1342130kvA4)) != null) {
            str = strLIZ;
        }
        int i2 = this.d;
        C1342130kvA c1342130kvA5 = this.c;
        if (c1342130kvA5 != null) {
            zLIZIZ = C432540Gqv.LIZIZ(c1342130kvA5);
        }
        al1(true, 0, str, "", "", i2, zLIZIZ);
    }

    public final void al1(boolean z, Integer num, String mvId, String str, String str2, int i, boolean z2) {
        String str3;
        Intrinsics.checkNotNullParameter(mvId, "mvId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String str4 = "0";
        if (z) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("status", str3);
        if (!z) {
            eventMapBuilderNewBuilder.appendParam("error_code", num);
            eventMapBuilderNewBuilder.appendParam("error_msg", str);
            eventMapBuilderNewBuilder.appendParam("log_id", str2);
        }
        eventMapBuilderNewBuilder.appendParam("mv_id", mvId);
        eventMapBuilderNewBuilder.appendParam("type", i);
        if (z2) {
            str4 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("operation_type", str4);
        TrackerAttributionWrapper.LIZJ("mv_template_collection_error_state", "com.ss.android.ugc.aweme.movie.presenter.MovieDetailViewModel", "com.ss.android.ugc.aweme.movie.presenter.MovieDetailViewModel", "monitorCollect", "(ZLjava/lang/String;IZLjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "0", eventMapBuilderNewBuilder.builder());
    }
}
