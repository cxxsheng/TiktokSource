package com.ss.android.ugc.aweme.commercialize.search;

import X.C0G0D;
import X.C0YOQ;
import X.C1566690qlM;
import X.C193I;
import X.C19779812Kj;
import X.C19818112Zc;
import X.C21400218iD;
import X.C875460YFx;
import X.C879230YUk;
import X.InterfaceC1572150quA;
import X.InterfaceC922660a0b;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.android.rifle.Rifle;
import com.bytedance.ies.android.rifle.container.ContainerViewStrategy;
import com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate;
import com.bytedance.ies.android.rifle.loader.IRifleContainerHandler;
import com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.hybrid.api.AdHybridServiceProvider;
import com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.commercialize.search.SearchAdLiveLynxDelegate;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchAdLiveLynxDelegate implements InterfaceC922660a0b {
    public final View LIZ;
    public AwemeRawAd LIZIZ;
    public Aweme LIZJ;
    public ViewGroup LIZLLL;
    public IRifleContainerViewHandler LJ;
    public String LJFF;
    public Function1<? super Pair<String, String>, Unit> LJI;
    public IKitViewService LJII;
    public long LJIIIIZZ;
    public boolean LJIIIZ;
    public String LJIIJ;

    @Override // X.InterfaceC922660a0b
    public final void LIZJ() {
        this.LJIIIIZZ = System.currentTimeMillis();
        LJIIIIZZ("play", "", false);
    }

    @Override // X.InterfaceC922660a0b
    public final void LIZLLL() {
        LJIIIIZZ("break", "", true);
    }

    @Override // X.InterfaceC922660a0b
    public final void LJI() {
        LJIIIIZZ("over", "", true);
    }

    @Override // X.InterfaceC922660a0b
    public final void unbind() {
        EventBusWrapper.unregister(this);
        IKitViewService iKitViewService = this.LJII;
        if (iKitViewService != null) {
            iKitViewService.sendEvent("viewDisappeared", null);
        }
        this.LJII = null;
        this.LJIIIZ = false;
    }

    @Override // X.InterfaceC922660a0b
    public final void LIZ() {
        IKitViewService iKitViewService = this.LJII;
        if (iKitViewService != null) {
            iKitViewService.sendEvent("viewShow", null);
        }
        LJIIIIZZ("othershow", UGCMonitor.TYPE_VIDEO, false);
        LJIIIIZZ("show", "", false);
        AwemeRawAd awemeRawAd = this.LIZIZ;
        if (awemeRawAd != null) {
            C875460YFx.LIZJ(awemeRawAd);
        }
    }

    @Override // X.InterfaceC922660a0b
    public final void LJ() {
        this.LJIIIZ = true;
        String string = null;
        C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("draw_ad", this.LIZIZ, "live_show_failed", null);
        c19818112ZcLJ.LIZJ(C879230YUk.LIZIZ(this.LIZJ), "anchor_id");
        Long lLIZJ = C879230YUk.LIZJ(this.LIZJ);
        if (lLIZJ != null) {
            string = lLIZJ.toString();
        }
        c19818112ZcLJ.LIZJ(string, "room_id");
        c19818112ZcLJ.LIZJ(2, "live_show_failed_reason");
        c19818112ZcLJ.LJIIIZ();
    }

    public SearchAdLiveLynxDelegate(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZ = itemView;
        this.LJI = AFLambdaS353S0000000_1.get$arr$(124);
    }

    @Override // X.InterfaceC922660a0b
    public final void LJFF(String refer) {
        Intrinsics.checkNotNullParameter(refer, "refer");
        LJIIIIZZ("click", refer, true);
        LJIIIIZZ("live_click_source", "", true);
        AwemeRawAd awemeRawAd = this.LIZIZ;
        if (awemeRawAd != null) {
            C875460YFx.LIZ(awemeRawAd);
        }
    }

    @Override // X.InterfaceC922660a0b
    public final Pair<String, String> LJII(Aweme aweme) {
        String lynxButtonUrl;
        List<AdLynxContainerModel> adLynxContainerModel;
        String lynxRawData = null;
        if (aweme == null || AwemeRawAdExtensions.LIZIZ(aweme) == null) {
            return null;
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null && (adLynxContainerModel = awemeRawAdLIZIZ.getAdLynxContainerModel()) != null) {
            for (AdLynxContainerModel adLynxContainerModel2 : adLynxContainerModel) {
                if (adLynxContainerModel2.getLynxType() == 13 && adLynxContainerModel2.getTemplateUrl() != null && adLynxContainerModel2.getLynxRawData() != null) {
                    return new Pair<>(adLynxContainerModel2.getTemplateUrl(), adLynxContainerModel2.getLynxRawData());
                }
            }
        }
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ2 != null) {
            lynxButtonUrl = awemeRawAdLIZIZ2.getLynxButtonUrl();
        } else {
            lynxButtonUrl = null;
        }
        AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ3 != null) {
            lynxRawData = awemeRawAdLIZIZ3.getLynxRawData();
        }
        return new Pair<>(lynxButtonUrl, lynxRawData);
    }

    @Subscribe
    public final void buttonClick(C1566690qlM buttonClickEvent) {
        Intrinsics.checkNotNullParameter(buttonClickEvent, "buttonClickEvent");
        this.LJFF = buttonClickEvent.LIZ.LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" productId:");
        sb.append(this.LJFF);
        sb.append(" localLifeLiveParams:");
        sb.append(buttonClickEvent.LIZ.LIZLLL());
        StringBuilderCache.release(sb);
        if (C193I.LJIIJJI(this.LJIIJ)) {
            this.LJI.invoke(new Pair(this.LJFF, buttonClickEvent.LIZ.LIZLLL()));
            if (buttonClickEvent.LIZ.LJI()) {
                LJFF(UGCMonitor.TYPE_VIDEO);
            }
        }
    }

    public final void LJIIIIZZ(String str, String str2, boolean z) {
        if (this.LIZJ != null && this.LIZIZ != null) {
            String string = null;
            C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("draw_ad", this.LIZIZ, str, null);
            if (str2 != null && str2.length() != 0) {
                c19818112ZcLJ.LIZLLL(str2, "refer");
            }
            if (z) {
                long j = 0;
                if (!this.LJIIIZ) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.LJIIIIZZ;
                    if (jCurrentTimeMillis >= 0) {
                        j = jCurrentTimeMillis;
                    }
                }
                c19818112ZcLJ.LIZLLL(Long.valueOf(j), "duration");
            }
            c19818112ZcLJ.LIZJ(C879230YUk.LIZIZ(this.LIZJ), "anchor_id");
            Long lLIZJ = C879230YUk.LIZJ(this.LIZJ);
            if (lLIZJ != null) {
                string = lLIZJ.toString();
            }
            c19818112ZcLJ.LIZJ(string, "room_id");
            c19818112ZcLJ.LJIIIZ();
        }
    }

    @Override // X.InterfaceC922660a0b
    public final void LIZIZ(final Aweme aweme, final String str, String str2, Function1<? super Pair<String, String>, Unit> enterRoom) {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        String first;
        String second;
        Gson gson;
        List<String> urlList;
        Intrinsics.checkNotNullParameter(enterRoom, "enterRoom");
        this.LIZJ = aweme;
        String json = null;
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        this.LIZIZ = awemeRawAdLIZIZ;
        this.LJI = enterRoom;
        this.LJIIJ = str2;
        EventBusWrapper.register(this);
        this.LIZLLL = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.x9);
        if (aweme != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            Pair<String, String> pairLJII = LJII(aweme);
            if (pairLJII != null) {
                first = pairLJII.getFirst();
            } else {
                first = null;
            }
            C0YOQ.LIZLLL(first, awemeRawAdLIZIZ2, 12);
            final ViewGroup viewGroup = this.LIZLLL;
            if (viewGroup != null) {
                Rifle.Companion companion = Rifle.Companion;
                String str3 = "";
                if (first == null) {
                    first = "";
                }
                RifleLoaderBuilder rifleLoaderBuilderWith = companion.with(first, new ContainerViewStrategy() { // from class: X.0Z0a
                    @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
                    public final boolean needAutoReleaseWhenDetached() {
                        return true;
                    }

                    @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
                    public final ViewGroup getContainerView() {
                        return viewGroup;
                    }

                    @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
                    public final ViewGroup.LayoutParams getLayoutParams() {
                        return new ViewGroup.LayoutParams(-1, -1);
                    }
                });
                Bundle bundle = new Bundle();
                AwemeRawAd awemeRawAd = this.LIZIZ;
                if (awemeRawAd != null) {
                    bundle.putLong("ad_id", C0G0D.LJII(awemeRawAd.getCreativeId()));
                    if (awemeRawAd.getGroupId() != null) {
                        bundle.putLong("aweme_group_id", C0G0D.LJII(awemeRawAd.getGroupId()));
                    }
                    UrlModel clickTrackUrlList = awemeRawAd.getClickTrackUrlList();
                    if (clickTrackUrlList != null && (urlList = clickTrackUrlList.getUrlList()) != null) {
                        JSONArray jSONArray = new JSONArray();
                        Iterator<String> it = urlList.iterator();
                        while (it.hasNext()) {
                            jSONArray.put(it.next());
                        }
                        bundle.putString("track_url_list", jSONArray.toString());
                    }
                    bundle.putString("bundle_download_app_log_extra", awemeRawAd.getLogExtra());
                    try {
                        InterfaceC1572150quA interfaceC1572150quALIZ = C19779812Kj.LIZ.LIZ();
                        if (interfaceC1572150quALIZ != null && (gson = interfaceC1572150quALIZ.getGson()) != null) {
                            json = gson.toJson(awemeRawAd);
                        }
                        bundle.putString("raw_ad_data", json);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.sea.sea170", "gbun", "java/lang/Exception", ProfileManager.VERSION);
                        e.getMessage();
                    }
                }
                rifleLoaderBuilderWith.params(bundle);
                rifleLoaderBuilderWith.uriLoadDelegate(new BaseUriLoadDelegate() { // from class: X.0Z0Z
                    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void onLoadFail(Uri uri, Throwable e2) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        Intrinsics.checkNotNullParameter(e2, "e");
                        SearchAdLiveLynxDelegate searchAdLiveLynxDelegate = this.a;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onLoadFail ");
                        sb.append(e2.getMessage());
                        StringBuilderCache.release(sb);
                        searchAdLiveLynxDelegate.getClass();
                        if (this.a.LIZ.getVisibility() == 8) {
                            return;
                        }
                        C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("draw_ad", this.a.LIZIZ, "othershow_fail", null);
                        c19818112ZcLJ.LIZLLL("card", "refer");
                        c19818112ZcLJ.LJIIIZ();
                        this.a.LIZ.setVisibility(8);
                    }

                    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) throws JSONException {
                        String second2;
                        UrlModel avatarThumb;
                        String secUid;
                        User author;
                        User author2;
                        User author3;
                        String nickname;
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        this.a.getClass();
                        SearchAdLiveLynxDelegate searchAdLiveLynxDelegate = this.a;
                        searchAdLiveLynxDelegate.LJII = iKitViewService;
                        if (iKitViewService != null) {
                            Aweme aweme2 = aweme;
                            String str4 = str;
                            searchAdLiveLynxDelegate.getClass();
                            JSONObject jSONObject = null;
                            try {
                                Pair<String, String> pairLJII2 = searchAdLiveLynxDelegate.LJII(aweme2);
                                String str5 = "";
                                if (pairLJII2 == null || (second2 = pairLJII2.getSecond()) == null) {
                                    second2 = "";
                                }
                                JSONObject jSONObject2 = new JSONObject(second2);
                                if (aweme2 != null && (author3 = aweme2.getAuthor()) != null && (nickname = author3.getNickname()) != null) {
                                    str5 = nickname;
                                }
                                JSONObject jSONObject3 = new JSONObject();
                                jSONObject3.put("nickname", str5);
                                Gson gson2 = GsonUtil.getGson();
                                if (aweme2 != null && (author2 = aweme2.getAuthor()) != null) {
                                    avatarThumb = author2.getAvatarThumb();
                                } else {
                                    avatarThumb = null;
                                }
                                jSONObject3.put("avatar_thumb", FastJSONObject.anyToJSONObject(gson2, avatarThumb));
                                jSONObject3.put("desc_string", str4);
                                if (aweme2 != null && (author = aweme2.getAuthor()) != null) {
                                    secUid = author.getSecUid();
                                } else {
                                    secUid = null;
                                }
                                jSONObject3.put("sec_uid", secUid);
                                JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("button_info");
                                if (jSONObjectOptJSONObject != null) {
                                    jSONObjectOptJSONObject.put("author", jSONObject3);
                                }
                                jSONObject = jSONObject2;
                            } catch (JSONException e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com1.sea.sea170", "aaut2i", "org/json/JSONException", ProfileManager.VERSION);
                            }
                            iKitViewService.sendEvent("feedButtonDataUpdate", jSONObject);
                        }
                    }
                });
                rifleLoaderBuilderWith.LJJIIJZLJL = "search_live_feed";
                ContextProviderFactory contextProviderFactory = rifleLoaderBuilderWith.LJ;
                LynxInitDataWrapper.Companion companion2 = LynxInitDataWrapper.Companion;
                Pair<String, String> pairLJII2 = LJII(aweme);
                if (pairLJII2 != null && (second = pairLJII2.getSecond()) != null) {
                    str3 = second;
                }
                contextProviderFactory.registerHolder(LynxInitDataWrapper.class, companion2.fromString(str3));
                IAdHybridService iAdHybridServiceLIZ = AdHybridServiceProvider.LIZ();
                if (iAdHybridServiceLIZ != null) {
                    iAdHybridServiceLIZ.LIZ(rifleLoaderBuilderWith);
                }
                IRifleContainerHandler iRifleContainerHandlerLoad = rifleLoaderBuilderWith.load();
                Intrinsics.checkNotNull(iRifleContainerHandlerLoad, "null cannot be cast to non-null type com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler");
                this.LJ = (IRifleContainerViewHandler) iRifleContainerHandlerLoad;
            }
        }
    }
}
