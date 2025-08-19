package com.ss.android.ugc.aweme.feed.ui.masklayer2.action;

import android.content.Context;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class FunsShareAction extends OptionAction {
    public final ActionsManager h;
    public final Context i;
    public final DmtToast j;
    public final DmtToast k;
    public Disposable l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FunsShareAction(ActionsManager actionsManager) {
        super(actionsManager);
        Intrinsics.checkNotNullParameter(actionsManager, "actionsManager");
        this.h = actionsManager;
        Context context = actionsManager.f;
        this.i = context;
        DmtToast dmtToastMakeNeutralToast = DmtToast.makeNeutralToast(context, R.string.__res_0x7f111c65);
        Intrinsics.checkNotNullExpressionValue(dmtToastMakeNeutralToast, "makeNeutralToast(...)");
        this.j = dmtToastMakeNeutralToast;
        DmtToast dmtToastMakeNeutralToast2 = DmtToast.makeNeutralToast(context, R.string.__res_0x7f111c66);
        Intrinsics.checkNotNullExpressionValue(dmtToastMakeNeutralToast2, "makeNeutralToast(...)");
        this.k = dmtToastMakeNeutralToast2;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b5  */
    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.view.View r12) {
        /*
            r11 = this;
            java.lang.String r0 = "v"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            X.0aCZ r0 = com.ss.android.ugc.aweme.feed.ui.masklayer2.api.ShareFansApi.LIZ
            r0.getClass()
            r0 = 0
            com.bytedance.ies.ugc.aweme.network.IRetrofitFactory r1 = com.bytedance.ies.ugc.aweme.network.RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(r0)
            java.lang.String r0 = "https://webcast.amemv.com"
            com.bytedance.ies.ugc.aweme.network.IBuilder r0 = r1.createBuilder(r0)
            com.bytedance.ies.ugc.aweme.network.IRetrofit r1 = r0.build()
            java.lang.Class<com.ss.android.ugc.aweme.feed.ui.masklayer2.api.ShareFansApi> r0 = com.ss.android.ugc.aweme.feed.ui.masklayer2.api.ShareFansApi.class
            java.lang.Object r2 = r1.create(r0)
            java.lang.String r0 = "create(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            com.ss.android.ugc.aweme.feed.ui.masklayer2.api.ShareFansApi r2 = (com.ss.android.ugc.aweme.feed.ui.masklayer2.api.ShareFansApi) r2
            com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager r0 = r11.h
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r0.b
            if (r1 == 0) goto Lb5
            java.lang.Long r0 = r1.authorUserId
            if (r0 == 0) goto Laa
            long r3 = r0.longValue()
        L34:
            com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager r0 = r11.h
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.b
            if (r0 == 0) goto L40
            java.lang.String r5 = r0.getSecAuthorUid()
            if (r5 != 0) goto L56
        L40:
            com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager r0 = r11.h
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.b
            if (r0 == 0) goto La7
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r0.getLiveRoom()
            if (r0 == 0) goto La7
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getOwner()
            if (r0 == 0) goto La7
            java.lang.String r5 = r0.getSecUid()
        L56:
            com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager r0 = r11.h
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.b
            if (r0 == 0) goto La4
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r0.getLiveRoom()
            if (r0 == 0) goto La4
            long r6 = r0.getId()
        L66:
            com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager r0 = r11.h
            java.lang.String r8 = r0.c
            java.lang.String r9 = r0.e
            r10 = 1
            io.reactivex.Observable r1 = r2.share(r3, r5, r6, r8, r9, r10)
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r1 = r1.subscribeOn(r0)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r4 = r1.observeOn(r0)
            kotlin.jvm.internal.ALambdaS906S0100000_22 r1 = new kotlin.jvm.internal.ALambdaS906S0100000_22
            r0 = 367(0x16f, float:5.14E-43)
            r1.<init>(r11, r0)
            Y.AConsumerS109S0100000_22 r3 = new Y.AConsumerS109S0100000_22
            r0 = 141(0x8d, float:1.98E-43)
            r3.<init>(r1, r0)
            kotlin.jvm.internal.ALambdaS906S0100000_22 r2 = new kotlin.jvm.internal.ALambdaS906S0100000_22
            r0 = 368(0x170, float:5.16E-43)
            r2.<init>(r11, r0)
            Y.AConsumerS109S0100000_22 r1 = new Y.AConsumerS109S0100000_22
            r0 = 141(0x8d, float:1.98E-43)
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r0 = r4.subscribe(r3, r1)
            r11.l = r0
            return
        La4:
            r6 = 0
            goto L66
        La7:
            java.lang.String r5 = ""
            goto L56
        Laa:
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r1.getLiveRoom()
            if (r0 == 0) goto Lb5
            java.lang.String r0 = r0.getOwnerUserIdString()
            goto Lb6
        Lb5:
            r0 = 0
        Lb6:
            long r3 = X.C918490Zts.LJFF(r0)
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.masklayer2.action.FunsShareAction.LIZ(android.view.View):void");
    }
}
