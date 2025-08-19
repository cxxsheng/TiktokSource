package com.ss.android.ugc.aweme.header;

import X.AbstractC1566370qkq;
import X.C0YTA;
import X.C21615119bm;
import X.C930390aD4;
import X.InterfaceC1057970dWq;
import X.InterfaceC1564960qiZ;
import Y.ACListenerS29S1100000_2;
import Y.ACListenerS3S1101000_2;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.mannor_data.model.StyleTemplate;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView;
import com.ss.android.ugc.aweme.comment.widgets.header.TopBarBusinessType;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeGlueOpenService;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeGlueService;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class AdCardHeaderView extends AbsCommentHeaderView {
    public static final /* synthetic */ int l = 0;
    public Map<String, ? extends Object> j;
    public final Lazy k;

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final int LJIIIIZZ() {
        return R.layout.__res_0x7f0d1f1b;
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final TopBarBusinessType LJIIJ() {
        return TopBarBusinessType.AD_CARD;
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final void LJIJ() {
        LJIJJ(0);
        super.LJIJ();
        LJJIFFI("show", null);
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final void LIZIZ() {
        JSONObject jSONObjectOptJSONObject;
        StyleTemplate styleTemplate;
        FragmentActivity fragmentActivity;
        Drawable background;
        JSONObject jSONObjectLJI = CommonAdUtilsKt.LJI(LIZLLL(), "1270");
        if (jSONObjectLJI == null || (jSONObjectOptJSONObject = jSONObjectLJI.optJSONObject("head_info")) == null) {
            return;
        }
        LJIJJ(0);
        String strOptString = jSONObjectOptJSONObject.optString("image_url");
        String strOptString2 = jSONObjectOptJSONObject.optString("name");
        String strOptString3 = jSONObjectOptJSONObject.optString("market_tag");
        int iOptInt = jSONObjectOptJSONObject.optInt("market_tag_source_id");
        final String strOptString4 = jSONObjectOptJSONObject.optString("selling_tag");
        int iOptInt2 = jSONObjectOptJSONObject.optInt("selling_tag_source_id");
        String strOptString5 = jSONObjectOptJSONObject.optString("button_text");
        SmartImageView smartImageView = (SmartImageView) LIZJ(R.id.zx);
        if (smartImageView != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(strOptString);
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.display();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, new ACListenerS40S0100000_2(this, 2308));
        }
        final DuxTextView duxTextView = (DuxTextView) LIZJ(R.id._23_res_0x7f0a04de);
        duxTextView.setText(strOptString2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS40S0100000_2(this, 2309));
        final DuxTextView duxTextView2 = (DuxTextView) LIZJ(R.id._2g_res_0x7f0a04c7);
        if (strOptString4 != null && strOptString4.length() != 0) {
            duxTextView2.setVisibility(0);
            duxTextView2.setText(strOptString4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS3S1101000_2(this, iOptInt2, strOptString4, 2));
        } else {
            duxTextView2.setVisibility(8);
        }
        TextView textView = (TextView) LIZJ(R.id._0v_res_0x7f0a0486);
        if (textView != null) {
            textView.setText(strOptString3);
        }
        View viewLIZJ = LIZJ(R.id._0w_res_0x7f0a0487);
        if (viewLIZJ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZJ, new ACListenerS3S1101000_2(this, iOptInt, strOptString3, 1));
        }
        TextView textView2 = (TextView) LIZJ(R.id.x5);
        if (textView2 != null) {
            textView2.setText(strOptString5);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZJ(R.id.x7), new ACListenerS29S1100000_2(this, strOptString5, 22));
        Context context = this.a;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            CommentService.LIZ.getClass();
            CommentColorMode commentColorModeLLIL = CommentServiceImpl.LLLL().LLIL(fragmentActivity);
            if (commentColorModeLLIL == null) {
                commentColorModeLLIL = CommentColorMode.MODE_LIGHT;
            }
            ((TextView) LIZJ(R.id._23_res_0x7f0a04de)).setTextColor(CommentColorUtil.LIZ(fragmentActivity, R.color.TextPrimary, commentColorModeLLIL));
            TextView textView3 = (TextView) LIZJ(R.id._0v_res_0x7f0a0486);
            if (textView3 != null) {
                textView3.setTextColor(CommentColorUtil.LIZ(fragmentActivity, R.color.__res_0x7f060198, commentColorModeLLIL));
            }
            ImageView imageView = (ImageView) LIZJ(R.id.j4j);
            if (imageView != null) {
                imageView.setColorFilter(new PorterDuffColorFilter(CommentColorUtil.LIZ(fragmentActivity, R.color.__res_0x7f060187, commentColorModeLLIL), PorterDuff.Mode.SRC_IN));
            }
            View viewLIZJ2 = LIZJ(R.id.j4j);
            if (viewLIZJ2 != null && (background = viewLIZJ2.getBackground()) != null) {
                background.setColorFilter(new PorterDuffColorFilter(CommentColorUtil.LIZ(fragmentActivity, R.color.__res_0x7f060187, commentColorModeLLIL), PorterDuff.Mode.SRC_IN));
            }
            TextView textView4 = (TextView) LIZJ(R.id.x5);
            if (textView4 != null) {
                textView4.setTextColor(CommentColorUtil.LIZ(fragmentActivity, R.color.__res_0x7f060198, commentColorModeLLIL));
            }
            TextView textView5 = (TextView) LIZJ(R.id._2g_res_0x7f0a04c7);
            if (textView5 != null) {
                textView5.setTextColor(CommentColorUtil.LIZ(fragmentActivity, R.color.__res_0x7f060198, commentColorModeLLIL));
            }
        }
        Intrinsics.checkNotNull(strOptString4);
        TimonTransmit.android_view_View_post(duxTextView, new Runnable() { // from class: X.044M
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DuxTextView duxTextView3 = duxTextView;
                String str = strOptString4;
                DuxTextView duxTextView4 = duxTextView2;
                try {
                    Object parent = duxTextView3.getParent();
                    Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
                    int width = ((View) parent).getWidth();
                    int width2 = duxTextView3.getWidth();
                    if (str != null && str.length() != 0) {
                        duxTextView3.setWidth(Math.min(width2, (int) (width - (duxTextView4.getPaint().measureText(str) + UIUtils.dip2Px(duxTextView4.getContext(), 10.0f)))));
                    } else {
                        duxTextView3.setWidth(Math.min(width2, width));
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.he.AdCardHeaderView$setTitleWidth$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        });
        try {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(LIZLLL());
            if (awemeRawAdLIZIZ != null) {
                styleTemplate = awemeRawAdLIZIZ.styleTemplate;
            } else {
                styleTemplate = null;
            }
            this.j = C0YTA.LIZ(styleTemplate);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.he.adc2", "inatpcon", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        LJJIFFI("show", null);
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final boolean LJIILL(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        LJJ(null, "blank", null);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIFFI(java.lang.String r17, org.json.JSONObject r18) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.header.AdCardHeaderView.LJJIFFI(java.lang.String, org.json.JSONObject):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdCardHeaderView(Context context, ViewGroup viewGroup, InterfaceC1057970dWq interfaceC1057970dWq) {
        super(context, viewGroup, interfaceC1057970dWq);
        Intrinsics.checkNotNullParameter(context, "context");
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(470));
    }

    public final void LJJ(Integer num, String str, String str2) {
        Unit unit;
        CommercializeGlueOpenService commercializeGlueOpenServiceLJIJJ = CommercializeGlueService.LJJIFFI().LJIJJ();
        User author = LIZLLL().getAuthor();
        Intrinsics.checkNotNull(author);
        if (author.isLive()) {
            Aweme awemeLIZLLL = LIZLLL();
            String eventType = LJIIIZ().getEventType();
            commercializeGlueOpenServiceLJIJJ.getClass();
            AbstractC1566370qkq.LJJIII(awemeLIZLLL, eventType);
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(LJFF());
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        commercializeGlueOpenServiceLJIJJ.LIZJ(this.a, LIZLLL(), (C21615119bm) this.k.getValue(), 81, btmSDK.createJumpSourceBtmToken("c88666.d717995", pageFinderVia, null), new InterfaceC1564960qiZ() { // from class: X.0e0x
            @Override // X.InterfaceC1564960qiZ
            public final void LIZ(int i) {
            }

            @Override // X.InterfaceC1564960qiZ
            public final /* synthetic */ void LIZIZ() {
            }
        });
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(LIZLLL());
        if (awemeRawAdLIZIZ != null) {
            ISendTrackService.LIZ.getClass();
            C930390aD4.LIZ().LIZ("click", awemeRawAdLIZIZ.getClickTrackUrlList(), awemeRawAdLIZIZ.getCreativeId(), awemeRawAdLIZIZ.getLogExtra());
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("click_type", str);
            if (str2 != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("detail_text", str2);
                if (num != null) {
                    jSONObject2.put("source_id", num.intValue());
                }
                jSONObject.put("detail_text", jSONObject2);
            }
            User author2 = LIZLLL().getAuthor();
            if (author2 != null) {
                long j = author2.roomId;
                if (j != 0) {
                    jSONObject.put("anchor_id", author2.getUid());
                    jSONObject.put("room_id", String.valueOf(j));
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.he.adc2", "sencle", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        LJJIFFI("click", jSONObject);
    }
}
