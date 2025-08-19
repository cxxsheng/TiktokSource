package com.ss.android.ugc.aweme.base.ui.anchor;

import X.C1031790cqc;
import X.C1325400kUB;
import X.C1340550ksc;
import X.C1556240qUV;
import X.C1972707hK;
import X.C493801pN;
import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.ComponentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.commercialize.views.AnchorLightWebPageViewServiceImpl;
import com.ss.android.ugc.aweme.commercialize.views.IAnchorLightWebPageViewService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.opensdk.OpenSDKUtils;
import com.ss.android.ugc.aweme.opensdk.model.OpenPlatformAnchorExtra;
import com.ss.android.ugc.aweme.utils.StringExt_androidKt;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS153S1100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class OpenPlatformFeedsAnchor extends BaseFeedsAnchor {
    public final View A;
    public OpenPlatformAnchorExtra.SubTitleStruct B;
    public OpenPlatformAnchorExtra C;
    public final Activity x;
    public final String y;
    public final DmtTextView z;

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void LJ() {
        AnchorLightWebPageViewServiceImpl.LIZ().LIZJ(this.x);
        super.LJ();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void LJJ() {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_entrance_show", LJJIFFI(), "com.ss.android.ugc.aweme.base.ui.anchor.OpenPlatformFeedsAnchor", "com.ss.android.ugc.aweme.base.ui.anchor.OpenPlatformFeedsAnchor", "mobAnchorShowRealImpl", "()V", "0");
    }

    public final Bundle LJJI() {
        AnchorInfo anchorInfo;
        Integer type;
        long id;
        String authorUid;
        AnchorInfo anchorInfo2;
        String logExtra;
        Music music;
        Bundle bundle = new Bundle();
        Aweme aweme = this.l;
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null && (type = anchorInfo.getType()) != null && type.intValue() == 15) {
            Aweme aweme2 = this.l;
            if (aweme2 != null && (music = aweme2.getMusic()) != null) {
                id = music.getId();
            } else {
                id = 0;
            }
            bundle.putLong("music_id", id);
            bundle.putString("enter_from", "mv_anchor_page");
            Aweme aweme3 = this.l;
            String str = "";
            if (aweme3 == null || (authorUid = aweme3.getAuthorUid()) == null) {
                authorUid = "";
            }
            bundle.putString("author_id", authorUid);
            String str2 = this.y;
            if (str2 == null) {
                str2 = "";
            }
            bundle.putString("diversion_enter_from", str2);
            bundle.putString("from_entrance", "anchor");
            Aweme aweme4 = this.l;
            if (aweme4 != null && (anchorInfo2 = aweme4.getAnchorInfo()) != null && (logExtra = anchorInfo2.getLogExtra()) != null) {
                str = logExtra;
            }
            bundle.putString("outer_anchor_info_log_extra", str);
        }
        return bundle;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d9  */
    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() {
        /*
            r14 = this;
            r8 = r14
            super.LIZLLL()
            com.ss.android.ugc.aweme.opensdk.model.OpenPlatformAnchorExtra r0 = r8.C
            r7 = 0
            if (r0 == 0) goto L13
            com.ss.android.ugc.aweme.opensdk.model.OpenPlatformAnchorExtra$AnchorInfo r0 = r0.getAnchorInfo()
            if (r0 == 0) goto L13
            java.lang.String r7 = r0.getSchema()
        L13:
            r5 = 1
            r6 = 0
            if (r7 == 0) goto L42
            int r0 = r7.length()
            if (r0 == 0) goto L42
            X.0ksc r0 = X.C1340550ksc.LIZ
            r0.getClass()
            boolean r0 = X.C1340550ksc.LJI(r7)
            if (r0 == 0) goto L42
            if (r7 == 0) goto L42
            com.ss.android.ugc.aweme.commercialize.views.IAnchorLightWebPageViewService r4 = com.ss.android.ugc.aweme.commercialize.views.AnchorLightWebPageViewServiceImpl.LIZ()
            android.app.Activity r3 = r8.x
            X.0qUV r2 = new X.0qUV
            java.lang.String r0 = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r0)
            r1 = r3
            androidx.core.app.ComponentActivity r1 = (androidx.core.app.ComponentActivity) r1
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.l
            r2.<init>(r7, r1, r0)
            r4.LIZLLL(r3, r2)
        L42:
            com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene r1 = r8.v
            com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene r0 = com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene.FEED
            if (r1 != r0) goto Lc2
            android.view.ViewGroup r0 = r8.j
            int r0 = r0.getVisibility()
            if (r0 == 0) goto Lc2
            com.ss.android.ugc.aweme.opensdk.model.OpenPlatformAnchorExtra$SubTitleStruct r0 = r8.B
            if (r0 == 0) goto Lc2
            java.lang.String r0 = r0.getName()
            if (r0 == 0) goto Lc2
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
            if (r0 != r5) goto Lc2
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.l
            if (r0 == 0) goto Lc2
            com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
            if (r0 == 0) goto Lc2
            int r3 = r0.getDuration()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.l
            boolean r0 = X.C21629519e6.LJJJIL(r0)
            if (r0 == 0) goto L8d
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r8.l
            if (r1 == 0) goto Ld9
            com.ss.ugc.aweme.ImageAlbumMusicInfo r0 = r1.imageAlbumMusicInfo
            if (r0 == 0) goto Ld5
            int r3 = r0.endTime
        L80:
            com.ss.ugc.aweme.ImageAlbumMusicInfo r0 = r1.imageAlbumMusicInfo
            if (r0 == 0) goto Lca
            int r0 = r0.beginTime
            if (r0 <= 0) goto Lc8
            if (r3 <= 0) goto Lc8
            if (r3 <= r0) goto Lc8
            int r3 = r3 - r0
        L8d:
            com.ss.android.ugc.aweme.opensdk.model.OpenPlatformAnchorExtra$SubTitleStruct r0 = r8.B
            if (r0 == 0) goto Lc2
            java.lang.Integer r0 = r0.getExpType()
            if (r0 == 0) goto Lc2
            int r2 = r0.intValue()
            com.ss.android.ugc.aweme.opensdk.model.OpenPlatformAnchorExtra$SubTitleStruct r0 = r8.B
            if (r0 == 0) goto Lc2
            java.lang.Integer r0 = r0.getExpTime()
            if (r0 == 0) goto Lc2
            int r1 = r0.intValue()
            if (r2 == 0) goto Lb3
            if (r2 == r5) goto Lc3
            r0 = 2
            if (r2 != r0) goto Lc2
            if (r3 < r1) goto Lb3
            r6 = r1
        Lb3:
            long r9 = (long) r3
            X.0cnr r11 = new X.0cnr
            r11.<init>()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r6)
            java.lang.Boolean r13 = java.lang.Boolean.FALSE
            r8.registerTask(r9, r11, r12, r13)
        Lc2:
            return
        Lc3:
            if (r3 < r1) goto Lb3
            int r6 = r3 - r1
            goto Lb3
        Lc8:
            if (r1 == 0) goto Ld9
        Lca:
            com.ss.android.ugc.aweme.music.model.Music r0 = r1.getMusic()
            if (r0 == 0) goto Ld9
            int r0 = r0.getDuration()
            goto Lda
        Ld5:
            r3 = -1
            if (r1 == 0) goto Ld9
            goto L80
        Ld9:
            r0 = 0
        Lda:
            int r3 = r0 * 1000
            goto L8d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.ui.anchor.OpenPlatformFeedsAnchor.LIZLLL():void");
    }

    public final Map<String, String> LJJIFFI() {
        String strOptString;
        String id;
        String styleId;
        String shareId;
        String authorUid;
        String aid;
        String logExtra;
        String logExtra2;
        String extra;
        AnchorInfo anchorInfo;
        AnchorInfo anchorInfo2;
        AnchorInfo anchorInfo3;
        AnchorInfo anchorInfo4;
        AnchorInfo anchorInfo5;
        OpenPlatformAnchorExtra.ShareInfo shareInfo;
        OpenPlatformAnchorExtra.ShareInfo shareInfo2;
        AnchorInfo anchorInfo6;
        JSONObject jSONObject = this.f8671m;
        if (jSONObject == null || (strOptString = jSONObject.optString("request_id")) == null) {
            strOptString = "";
        }
        LogPbBean logPbBean = new LogPbBean();
        logPbBean.setImprId(strOptString);
        Aweme aweme = this.l;
        if (aweme == null || (anchorInfo6 = aweme.getAnchorInfo()) == null || (id = anchorInfo6.getId()) == null) {
            id = "";
        }
        OpenPlatformAnchorExtra openPlatformAnchorExtra = this.C;
        if (openPlatformAnchorExtra == null || (shareInfo2 = openPlatformAnchorExtra.getShareInfo()) == null || (styleId = shareInfo2.getStyleId()) == null) {
            styleId = "";
        }
        OpenPlatformAnchorExtra openPlatformAnchorExtra2 = this.C;
        if (openPlatformAnchorExtra2 == null || (shareInfo = openPlatformAnchorExtra2.getShareInfo()) == null || (shareId = shareInfo.getShareId()) == null) {
            shareId = "";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZ(logPbBean));
        Aweme aweme2 = this.l;
        if (aweme2 == null || (authorUid = aweme2.getAuthorUid()) == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        Aweme aweme3 = this.l;
        if (aweme3 == null || (aid = aweme3.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        String str = this.y;
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("anchor_type", "third_party");
        eventMapBuilderNewBuilder.appendParam("client_key", id);
        eventMapBuilderNewBuilder.appendParam("style_id", styleId);
        eventMapBuilderNewBuilder.appendParam("share_id", shareId);
        Aweme aweme4 = this.l;
        String logExtra3 = null;
        if (aweme4 != null && (anchorInfo5 = aweme4.getAnchorInfo()) != null) {
            logExtra = anchorInfo5.getLogExtra();
        } else {
            logExtra = null;
        }
        eventMapBuilderNewBuilder.appendParam("log_extra", logExtra);
        C1031790cqc.LIZ(eventMapBuilderNewBuilder, this.o);
        C1325400kUB.LIZ(eventMapBuilderNewBuilder, this.C);
        OpenPlatformAnchorExtra openPlatformAnchorExtra3 = this.C;
        Aweme aweme5 = this.l;
        if (aweme5 != null && (anchorInfo4 = aweme5.getAnchorInfo()) != null) {
            logExtra2 = anchorInfo4.getLogExtra();
        } else {
            logExtra2 = null;
        }
        C1325400kUB.LJIILJJIL(eventMapBuilderNewBuilder, openPlatformAnchorExtra3, logExtra2);
        C1325400kUB.LJIILIIL(eventMapBuilderNewBuilder, this.C);
        OpenPlatformAnchorExtra openPlatformAnchorExtra4 = this.C;
        Aweme aweme6 = this.l;
        if (aweme6 != null && (anchorInfo3 = aweme6.getAnchorInfo()) != null) {
            anchorInfo3.getLogExtra();
        }
        C1325400kUB.LJIILL(eventMapBuilderNewBuilder, openPlatformAnchorExtra4);
        Aweme aweme7 = this.l;
        if (aweme7 != null && (anchorInfo2 = aweme7.getAnchorInfo()) != null) {
            extra = anchorInfo2.getExtra();
        } else {
            extra = null;
        }
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) C493801pN.LIZ(id, extra));
        C1325400kUB.LIZIZ(eventMapBuilderNewBuilder, this.C, this.l);
        Aweme aweme8 = this.l;
        if (aweme8 != null && (anchorInfo = aweme8.getAnchorInfo()) != null) {
            logExtra3 = anchorInfo.getLogExtra();
        }
        JSONObject jSONObjectOrNull = StringExt_androidKt.toJSONObjectOrNull(logExtra3);
        if (jSONObjectOrNull != null) {
            Iterator<String> itKeys = jSONObjectOrNull.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    if (!eventMapBuilderNewBuilder.containsKey(next)) {
                        eventMapBuilderNewBuilder.appendParam(next, jSONObjectOrNull.optString(next, ""));
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ba.ui.an.ope142", "alexp", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        return mapBuilder;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void mobAnchorClickRealImpl(Integer num) {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_entrance_click", LJJIFFI(), "com.ss.android.ugc.aweme.base.ui.anchor.OpenPlatformFeedsAnchor", "com.ss.android.ugc.aweme.base.ui.anchor.OpenPlatformFeedsAnchor", "mobAnchorClickRealImpl", "(Ljava/lang/Integer;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void onClick(View view) {
        OpenPlatformAnchorExtra.AnchorInfo anchorInfo;
        String schema;
        super.onClick(view);
        OpenPlatformAnchorExtra openPlatformAnchorExtra = this.C;
        if (openPlatformAnchorExtra != null && (anchorInfo = openPlatformAnchorExtra.getAnchorInfo()) != null && (schema = anchorInfo.getSchema()) != null && schema.length() != 0 && schema != null) {
            C1340550ksc.LIZ.getClass();
            if (C1340550ksc.LJI(schema)) {
                IAnchorLightWebPageViewService iAnchorLightWebPageViewServiceLIZ = AnchorLightWebPageViewServiceImpl.LIZ();
                Activity activity = this.x;
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                iAnchorLightWebPageViewServiceLIZ.LJFF(activity, new C1556240qUV(schema, (ComponentActivity) activity, this.l));
                iAnchorLightWebPageViewServiceLIZ.show(this.x, this.y);
                return;
            }
            OpenPlatformAnchorExtra openPlatformAnchorExtra2 = this.C;
            if (openPlatformAnchorExtra2 != null && C1325400kUB.LJIIJ(openPlatformAnchorExtra2)) {
                C1325400kUB.LJIIIIZZ(this.C, this.x, schema, this.l, this.y, new ALambdaS153S1100000_28(this, schema, 1));
                return;
            }
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.x, schema);
            smartRouteBuildRoute.withParam("enter_from", "mv_anchor_page");
            smartRouteBuildRoute.withParam(LJJI());
            smartRouteBuildRoute.open();
            return;
        }
        Aweme aweme = this.l;
        if (aweme != null) {
            OpenSDKUtils.LIZ(this.x, aweme, aweme.getAnchorInfo(), this.y);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void LJIILLIIL(JSONObject jSONObject, Aweme aweme) throws Resources.NotFoundException {
        String extra;
        String title;
        OpenPlatformAnchorExtra.AnchorInfo anchorInfo;
        String icon;
        OpenPlatformAnchorExtra.AnchorInfo anchorInfo2;
        AnchorInfo anchorInfo3;
        String name;
        OpenPlatformAnchorExtra.AnchorInfo anchorInfo4;
        AnchorInfo anchorInfo5;
        AnchorInfo anchorInfo6;
        super.LJIILLIIL(jSONObject, aweme);
        String str = "";
        if (aweme == null || (anchorInfo6 = aweme.getAnchorInfo()) == null || (extra = anchorInfo6.getExtra()) == null) {
            extra = "";
        }
        this.C = OpenSDKUtils.LIZJ(extra);
        OpenPlatformAnchorExtra.SubTitleStruct subTitleStruct = null;
        if (aweme != null && (anchorInfo5 = aweme.getAnchorInfo()) != null) {
            title = anchorInfo5.getTitle();
        } else {
            title = null;
        }
        if (TextUtils.isEmpty(title)) {
            DmtTextView dmtTextView = this.f;
            OpenPlatformAnchorExtra openPlatformAnchorExtra = this.C;
            if (openPlatformAnchorExtra == null || (anchorInfo4 = openPlatformAnchorExtra.getAnchorInfo()) == null || (name = anchorInfo4.getName()) == null) {
                name = "";
            }
            dmtTextView.setText(name);
        }
        if (aweme == null || (anchorInfo3 = aweme.getAnchorInfo()) == null || anchorInfo3.getIcon() == null) {
            RemoteImageView remoteImageView = this.c;
            OpenPlatformAnchorExtra openPlatformAnchorExtra2 = this.C;
            if (openPlatformAnchorExtra2 != null && (anchorInfo = openPlatformAnchorExtra2.getAnchorInfo()) != null && (icon = anchorInfo.getIcon()) != null) {
                str = icon;
            }
            FrescoHelper.bindImage(remoteImageView, str);
        }
        OpenPlatformAnchorExtra openPlatformAnchorExtra3 = this.C;
        if (openPlatformAnchorExtra3 != null && (anchorInfo2 = openPlatformAnchorExtra3.getAnchorInfo()) != null) {
            subTitleStruct = anchorInfo2.getSubTitleStruct();
        }
        this.B = subTitleStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenPlatformFeedsAnchor(ViewGroup parent, Activity activity, String str) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.x = activity;
        this.y = str;
        this.z = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.tsr);
        this.A = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.t_v);
    }
}
