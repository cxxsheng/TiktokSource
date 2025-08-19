package com.ss.android.ugc.aweme.feed.anchor;

import X.C0Y0O;
import X.C1031790cqc;
import X.C1068800doJ;
import X.C1079320e5H;
import X.C1544500qBZ;
import X.C1972707hK;
import X.C1IUN;
import X.C21563219Kh;
import X.C882420Ycn;
import X.InterfaceC1557730qWu;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.anchor.AnchorsServiceImpl;
import com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor;
import com.ss.android.ugc.aweme.base.ui.anchor.IAnchorsService;
import com.ss.android.ugc.aweme.commercialize.anchors.api.AnchorServiceProvider;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.ClickDescLayerMaskPopViewFragment;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.search.ParamsBundle;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class XiguaFeedAnchor extends BaseFeedsAnchor {
    public HashMap<String, String> A;
    public final Activity x;
    public final String y;
    public final Function3<Activity, String, String, Boolean> z;

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void LJJ() throws JSONException {
        AnchorInfo anchorInfo;
        String openUrl;
        String host;
        IAppLogDepend iAppLogDepend;
        LJJI("anchor_entrance_show");
        Aweme aweme = this.l;
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null && (openUrl = anchorInfo.getOpenUrl()) != null && (host = Uri.parse(openUrl).getHost()) != null && host.equals("webcast_live_appointment") && (iAppLogDepend = C1544500qBZ.LIZIZ) != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from_merge", this.y);
            eventMapBuilderNewBuilder.appendParam("enter_method", "official_video_feed");
            iAppLogDepend.onEventV3Map("livesdk_live_program_entrance_show", eventMapBuilderNewBuilder.builder());
        }
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void mobAnchorClickRealImpl(Integer num) throws JSONException {
        LJJI("anchor_entrance_click");
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void onClick(View view) {
        String openUrl;
        FragmentActivity fragmentActivity;
        ClickDescLayerMaskPopViewFragment clickDescLayerMaskPopViewFragment;
        com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermask.ClickDescLayerMaskPopViewFragment clickDescLayerMaskPopViewFragment2;
        AnchorInfo anchorInfo;
        super.onClick(view);
        if (this.x != null && this.l != null) {
            IAnchorsService iAnchorsServiceLIZ = AnchorsServiceImpl.LIZ();
            if (iAnchorsServiceLIZ != null) {
                iAnchorsServiceLIZ.setOtherAnchorIsPlaying();
            }
            Function3<Activity, String, String, Boolean> function3 = this.z;
            Context context = null;
            if (function3 != null) {
                Activity activity = this.x;
                Aweme aweme = this.l;
                if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null) {
                    openUrl = anchorInfo.getOpenUrl();
                } else {
                    openUrl = null;
                }
                if (function3.invoke(activity, "click_from_anchor", openUrl).booleanValue()) {
                    try {
                        if (this.v == QUIModuleBusinessScene.FEED_LAYER_MASK) {
                            if (view != null) {
                                context = view.getContext();
                            }
                            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                                Fragment fragmentFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag(com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermask.ClickDescLayerMaskPopViewFragment.class.getCanonicalName());
                                if (fragmentFindFragmentByTag != null && (fragmentFindFragmentByTag instanceof com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermask.ClickDescLayerMaskPopViewFragment) && (clickDescLayerMaskPopViewFragment2 = (com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermask.ClickDescLayerMaskPopViewFragment) fragmentFindFragmentByTag) != null && !clickDescLayerMaskPopViewFragment2.isDetached() && clickDescLayerMaskPopViewFragment2.isAdded()) {
                                    ((com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermask.ClickDescLayerMaskPopViewFragment) fragmentFindFragmentByTag).dismissAllowingStateLoss();
                                }
                                Fragment fragmentFindFragmentByTag2 = fragmentActivity.getSupportFragmentManager().findFragmentByTag(ClickDescLayerMaskPopViewFragment.class.getCanonicalName());
                                if (fragmentFindFragmentByTag2 != null && (fragmentFindFragmentByTag2 instanceof ClickDescLayerMaskPopViewFragment) && (clickDescLayerMaskPopViewFragment = (ClickDescLayerMaskPopViewFragment) fragmentFindFragmentByTag2) != null && !clickDescLayerMaskPopViewFragment.isDetached() && clickDescLayerMaskPopViewFragment.isAdded()) {
                                    ((ClickDescLayerMaskPopViewFragment) fragmentFindFragmentByTag2).dismissAllowingStateLoss();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.an.xig2", "ocl", "java/lang/Throwable", ProfileManager.VERSION);
                        return;
                    }
                }
            }
            InterfaceC1557730qWu interfaceC1557730qWuLIZ = AnchorServiceProvider.LIZ();
            if (interfaceC1557730qWuLIZ != null) {
                interfaceC1557730qWuLIZ.openSchema(this.x, this.l, this.y, Boolean.FALSE, null);
            }
        }
    }

    public final void LJJI(String str) throws JSONException {
        Object objValueOf;
        String authorUid;
        String id;
        String requestId;
        String openUrl;
        String title;
        String str2;
        AwemeRawAd awemeRawAdLIZIZ;
        AnchorInfo anchorInfo;
        String openUrl2;
        Uri uri;
        String queryParameter;
        Uri uri2;
        String path;
        AnchorInfo anchorInfo2;
        AnchorInfo anchorInfo3;
        String aid;
        AnchorInfo anchorInfo4;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_label");
        eventMapBuilderNewBuilder.appendParam("enter_from", this.y);
        Aweme aweme = this.l;
        String str3 = "";
        if (aweme == null) {
            objValueOf = "";
        } else {
            objValueOf = Integer.valueOf(aweme.getAwemeType());
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", objValueOf);
        Aweme aweme2 = this.l;
        if (aweme2 == null || (authorUid = aweme2.getAuthorUid()) == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        Aweme aweme3 = this.l;
        if (aweme3 == null || (anchorInfo4 = aweme3.getAnchorInfo()) == null || (id = anchorInfo4.getId()) == null) {
            id = "";
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", id);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        Aweme aweme4 = this.l;
        String aid2 = null;
        if (aweme4 != null) {
            requestId = aweme4.getRequestId();
        } else {
            requestId = null;
        }
        eventMapBuilderNewBuilder.appendParam("log_pb", c882420Ycn.LIZIZ(requestId));
        Aweme aweme5 = this.l;
        if (aweme5 != null && (aid = aweme5.getAid()) != null) {
            str3 = aid;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str3);
        JSONObject jSONObject = new JSONObject();
        Aweme aweme6 = this.l;
        if (aweme6 != null && (anchorInfo3 = aweme6.getAnchorInfo()) != null) {
            openUrl = anchorInfo3.getOpenUrl();
        } else {
            openUrl = null;
        }
        jSONObject.put("value", openUrl);
        eventMapBuilderNewBuilder.appendParam("related_component", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) this.A);
        Aweme aweme7 = this.l;
        if (aweme7 != null && (anchorInfo2 = aweme7.getAnchorInfo()) != null) {
            title = anchorInfo2.getTitle();
        } else {
            title = null;
        }
        eventMapBuilderNewBuilder.appendParam("sub_page_title", title);
        Aweme aweme8 = this.l;
        if (aweme8 != null && (anchorInfo = aweme8.getAnchorInfo()) != null && (openUrl2 = anchorInfo.getOpenUrl()) != null && (uri = Uri.parse(openUrl2)) != null && (queryParameter = uri.getQueryParameter("url")) != null && (uri2 = Uri.parse(queryParameter)) != null && (path = uri2.getPath()) != null) {
            if (StringsKt__StringsJVMKt.endsWith$default(path, "mvideo.html", false, 2, null)) {
                str2 = "mvideo";
            } else if (StringsKt__StringsJVMKt.endsWith$default(path, "lvideo.html", false, 2, null)) {
                str2 = "lvideo";
            } else if (StringsKt__StringsJVMKt.endsWith$default(path, "author.html", false, 2, null)) {
                str2 = "author";
            } else if (StringsKt__StringsJVMKt.endsWith$default(path, "theme.html", false, 2, null)) {
                str2 = "theme";
            } else if (StringsKt__StringsJVMKt.endsWith$default(path, "default.html", false, 2, null)) {
                str2 = LiveAudienceAvatarConfig.DEFAULT;
            } else {
                str2 = "other";
            }
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("sub_page_type", str2);
        C1031790cqc.LIZ(eventMapBuilderNewBuilder, this.o);
        Aweme aweme9 = this.l;
        if (aweme9 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme9)) != null) {
            eventMapBuilderNewBuilder.appendParam("cid", awemeRawAdLIZIZ.getCreativeIdStr());
            eventMapBuilderNewBuilder.appendParam("log_extra", awemeRawAdLIZIZ.getLogExtra());
        }
        Aweme aweme10 = this.l;
        if (aweme10 != null && aweme10.isAwemeFromXiGua()) {
            C0Y0O c0y0oF = C1IUN.LIZJ.F();
            Activity activity = this.x;
            ParamsBundle paramsBundle = new ParamsBundle();
            paramsBundle.put((Class<Class>) Aweme.class, (Class) this.l);
            Map<String, String> mapLIZIZ = c0y0oF.LIZIZ(activity, str, paramsBundle);
            if (mapLIZIZ != null) {
                for (Map.Entry<String, String> entry : mapLIZIZ.entrySet()) {
                    eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
                }
            }
            eventMapBuilderNewBuilder.appendParam("enter_method", "click_label");
        }
        Activity activity2 = this.x;
        String str4 = this.y;
        Aweme aweme11 = this.l;
        if (aweme11 != null) {
            aid2 = aweme11.getAid();
        }
        C1068800doJ.LJFF(eventMapBuilderNewBuilder, C1079320e5H.LIZIZ(activity2, str4, aid2), CollectionsKt__CollectionsKt.emptyList());
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            iAppLogDepend.onEventV3Map(str, eventMapBuilderNewBuilder.builder());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0007  */
    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL(org.json.JSONObject r7, com.ss.android.ugc.aweme.feed.model.Aweme r8) throws android.content.res.Resources.NotFoundException {
        /*
            r6 = this;
            super.LJIILLIIL(r7, r8)
            r5 = 0
            if (r8 == 0) goto L7
            goto L9
        L7:
            r1 = r5
            goto L13
        L9:
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r8.getAnchorInfo()     // Catch: com.google.gson.JsonSyntaxException -> L24
            if (r0 == 0) goto L7
            java.lang.String r1 = r0.getLogExtra()     // Catch: com.google.gson.JsonSyntaxException -> L24
        L13:
            java.util.HashMap r0 = new java.util.HashMap     // Catch: com.google.gson.JsonSyntaxException -> L24
            r0.<init>()     // Catch: com.google.gson.JsonSyntaxException -> L24
            java.lang.Class r0 = r0.getClass()     // Catch: com.google.gson.JsonSyntaxException -> L24
            java.lang.Object r0 = com.ss.android.ugc.aweme.utils.GsonUtil.fromJson(r1, r0)     // Catch: com.google.gson.JsonSyntaxException -> L24
            java.util.HashMap r0 = (java.util.HashMap) r0     // Catch: com.google.gson.JsonSyntaxException -> L24
            r5 = r0
            goto L30
        L24:
            r4 = move-exception
            java.lang.String r3 = "com/google/gson/JsonSyntaxException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.f.an.xig2"
            java.lang.String r0 = "bi"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L30:
            r6.A = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.anchor.XiguaFeedAnchor.LJIILLIIL(org.json.JSONObject, com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XiguaFeedAnchor(ViewGroup parent, Activity activity, String str, C21563219Kh c21563219Kh) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.x = activity;
        this.y = str;
        this.z = c21563219Kh;
    }
}
