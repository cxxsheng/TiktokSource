package com.ss.android.ugc.aweme.profile.ui;

import X.C0XNL;
import X.C10W6;
import X.C1318004z1;
import android.content.Context;
import android.net.Uri;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.CenterImageSpan;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.profile.model.LinkAreaInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.LinkAreaLayout;
import com.ss.android.ugc.aweme.widget.flowlayout.FlowLayout;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public class LinkAreaLayout extends FlowLayout {
    public static final /* synthetic */ int n = 0;
    public List<LinkAreaInfo> k;
    public final SparseArray<Integer> l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11897m;

    @Override // com.ss.android.ugc.aweme.widget.flowlayout.FlowLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.lin34", "com_ss_android_ugc_aweme_profile_ui_LinkAreaLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v2 */
    public final void LIZIZ(final User user) {
        final String str;
        final String schema;
        if (user != null && user.getLinkAreaInfoList() != null && !user.getLinkAreaInfoList().isEmpty()) {
            this.k = user.getLinkAreaInfoList();
            ?? r6 = 0;
            setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
            this.l.put(1, Integer.valueOf(R.drawable.__res_0x7f0850c8));
            List<LinkAreaInfo> linkAreaInfoList = user.getLinkAreaInfoList();
            if (C10W6.LJIL(user)) {
                str = "personal_homepage";
            } else {
                str = "others_homepage";
            }
            for (final LinkAreaInfo linkAreaInfo : linkAreaInfoList) {
                C1318004z1 c1318004z1 = new C1318004z1(getContext());
                CenterImageSpan centerImageSpan = new CenterImageSpan(getContext(), this.l.get(linkAreaInfo.getLinkItemType()).intValue());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[label] ");
                sb.append(linkAreaInfo.getTitle());
                SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, centerImageSpan, r6, 7, 17);
                c1318004z1.setText(spannableString);
                String queryParameter = "";
                if (linkAreaInfo.getSchema() == null) {
                    schema = "";
                } else {
                    schema = linkAreaInfo.getSchema();
                }
                final String uid = user.getUid();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1318004z1, new View.OnClickListener() { // from class: X.0tfr
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        LinkAreaLayout linkAreaLayout = this.a;
                        LinkAreaInfo linkAreaInfo2 = linkAreaInfo;
                        final String str2 = uid;
                        final String str3 = str;
                        final String str4 = schema;
                        final User user2 = user;
                        linkAreaLayout.getClass();
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_click", (Map<String, String>) LinkAreaLayout.LIZ(linkAreaInfo2.getSchema(), str2, str3), "com.ss.android.ugc.aweme.profile.ui.LinkAreaLayout", "com.ss.android.ugc.aweme.profile.ui.LinkAreaLayout", "lambda$showLinkInfoView$0", "(Lcom/ss/android/ugc/aweme/profile/model/LinkAreaInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/profile/model/User;Landroid/view/View;)V", "0");
                        linkAreaInfo2.setSchema(BdpApiUtils.schemaAppendEntranceParams(str4, new JSONObject(str4, str3, str2, user2) { // from class: X.0tfs
                            {
                                String str5;
                                try {
                                    if (BdpApiUtils.isMicroAppSchema(str4)) {
                                        str5 = "micro_app";
                                    } else {
                                        str5 = "micro_game";
                                    }
                                    put("_param_for_special", str5);
                                    put("entrance_form", "solid_entrance");
                                    put("enter_from_merge", str3);
                                    put("enter_position", "elite");
                                    put("author_id", str2);
                                    put(Scene.SCENE_SERVICE, MicroConstants.Scene.COMPANY_PAGE);
                                    put("launch_from", str3);
                                    put("location", "elite");
                                    put("aweme_uid", C10W6.LIZLLL(user2));
                                } catch (JSONException e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.LinkAreaLayout$1", "<i", "org/json/JSONException", ProfileManager.VERSION);
                                }
                            }
                        }));
                        SmartRouter.buildRoute(linkAreaLayout.getContext(), linkAreaInfo2.getSchema()).open();
                    }
                });
                TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_show", (Map<String, String>) LIZ(linkAreaInfo.getSchema(), uid, str), "com.ss.android.ugc.aweme.profile.ui.LinkAreaLayout", "com.ss.android.ugc.aweme.profile.ui.LinkAreaLayout", "showLinkInfoView", "(Lcom/ss/android/ugc/aweme/profile/model/LinkAreaInfo;Lcom/ss/android/ugc/aweme/profile/model/User;Ljava/lang/String;)V", "0");
                addView(c1318004z1);
                if (linkAreaInfo.getLinkItemType() == 1 && this.f11897m) {
                    IMiniAppService service = MiniAppServiceProxy.inst().getService();
                    try {
                        queryParameter = Uri.parse(linkAreaInfo.getSchema()).getQueryParameter(Constants.APP_ID);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.lin34", "gappid", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    service.preloadMiniApp(queryParameter, 1);
                }
                r6 = 0;
            }
            this.f11897m = r6;
            return;
        }
        setVisibility(8);
    }

    public LinkAreaLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.l = new SparseArray<>();
        this.f11897m = true;
    }

    public static Map LIZ(String str, String str2, String str3) {
        String queryParameter;
        String str4;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        try {
            queryParameter = Uri.parse(str).getQueryParameter(Constants.APP_ID);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.lin34", "gappid", "java/lang/Exception", ProfileManager.VERSION);
            queryParameter = "";
        }
        eventMapBuilderNewBuilder.appendParam("mp_id", queryParameter);
        if (BdpApiUtils.isMicroAppSchema(str)) {
            str4 = "micro_app";
        } else {
            str4 = "micro_game";
        }
        eventMapBuilderNewBuilder.appendParam("_param_for_special", str4);
        eventMapBuilderNewBuilder.appendParam("entrance_form", "solid_entrance");
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", str3);
        eventMapBuilderNewBuilder.appendParam("enter_position", "elite");
        eventMapBuilderNewBuilder.appendParam("author_id", str2);
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, MicroConstants.Scene.COMPANY_PAGE);
        eventMapBuilderNewBuilder.appendParam("launch_from", str3);
        eventMapBuilderNewBuilder.appendParam("location", "elite");
        return eventMapBuilderNewBuilder.builder();
    }
}
