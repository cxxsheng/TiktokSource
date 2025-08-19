package com.ss.android.ugc.aweme.xsearch.video;

import X.C0VSS;
import X.C0Y4G;
import X.C0YAO;
import X.C0YAV;
import X.C1181120gjT;
import X.C16EO;
import X.C873950YAc;
import X.C873970YAe;
import X.C874150YAw;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.StylesDiffMap;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.widget.DiggLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.search.components.model.SearchBtmInfo;
import com.ss.android.ugc.aweme.search.op.utils.SearchJson;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.ss.android.ugc.aweme.xsearch.base.PreloadedLynxUI;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class LynxSearchVideo extends PreloadedLynxUI<SearchVideoForLynx> implements C0YAV {
    public static final Lazy<Set<String>> a = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(626));

    @Override // X.InterfaceC1222520hoF
    public final String searchTagName() {
        return "search-video";
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void measure() {
        super.measure();
    }

    @LynxUIMethod
    public final void pause() {
        ((SearchVideoForLynx) this.mView).LJIJJ();
    }

    @LynxUIMethod
    public final void play() {
        ((SearchVideoForLynx) this.mView).LJIJJLI();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final JSONObject getPlatformCustomInfo() {
        return ((SearchVideoForLynx) getView()).getCustomInfo();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void destroy() {
        super.destroy();
        DiggLayout diggLayout = ((SearchVideoForLynx) this.mView).q;
        if (diggLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(diggLayout);
            diggLayout.LIZ();
        }
        C874150YAw.LIZ.remove(Integer.valueOf(hashCode()));
    }

    public LynxSearchVideo(LynxContext lynxContext) {
        super(lynxContext);
    }

    @Override // X.InterfaceC873960YAd
    public final void tryBindSessionIdFromParent(LynxContext lynxContext) {
        C0YAO.LIZ(this, lynxContext);
    }

    @LynxProp(name = "autoplay")
    public final void setAutoPlay(boolean z) {
        ((SearchVideoForLynx) this.mView).setAutoPlay(z);
    }

    @LynxProp(name = "duration")
    public final void setDuration(float f) {
        ((SearchVideoForLynx) this.mView).setPlayClipDuration(f);
    }

    @LynxProp(name = "showguide")
    public final void setGuide(boolean z) {
        ((SearchVideoForLynx) this.mView).setGuide(z);
    }

    @LynxProp(name = "isplayclip")
    public final void setIsPlayClip(boolean z) {
        ((SearchVideoForLynx) this.mView).setIsPlayClip(z);
    }

    @LynxProp(name = "muted")
    public final void setMuted(boolean z) {
        ((SearchVideoForLynx) this.mView).setMuted(z);
    }

    @LynxProp(name = "playbackRate")
    public final void setPlaybackRate(float f) {
        ((SearchVideoForLynx) this.mView).setPlaybackRate(f);
    }

    @LynxProp(name = "poster")
    public final void setPoster(String str) throws Throwable {
        ((SearchVideoForLynx) this.mView).setPoster(str);
    }

    @LynxProp(name = "showprogressbar")
    public final void setProgressBar(boolean z) {
        ((SearchVideoForLynx) this.mView).setProgressBar(z);
    }

    @LynxProp(name = "repeat")
    public final void setRepeat(boolean z) {
        ((SearchVideoForLynx) this.mView).setRepeat(z);
    }

    @LynxProp(name = "startplaytime")
    public final void setStartPlayTime(float f) {
        ((SearchVideoForLynx) this.mView).setStartPlayTime(f);
    }

    @LynxProp(name = "watchedmonitor")
    public final void setWatchedMonitor(boolean z) {
        ((SearchVideoForLynx) this.mView).setWatchedMonitor(z);
    }

    @LynxProp(name = "cachekey")
    public final void setCacheKey(String cacheKey) {
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        ((SearchVideoForLynx) this.mView).setCacheKey(cacheKey);
    }

    @LynxProp(name = "inittime")
    public final void setInitialStartTime(int i) {
        SearchVideoForLynx searchVideoForLynx = (SearchVideoForLynx) this.mView;
        if (searchVideoForLynx != null) {
            searchVideoForLynx.setInitialStartTime(i);
        }
    }

    @LynxProp(name = "objectfit")
    public final void setObjectFit(String objectFit) {
        Intrinsics.checkNotNullParameter(objectFit, "objectFit");
        ((SearchVideoForLynx) this.mView).setObjectFit(objectFit);
    }

    @LynxProp(name = "placeholdercolor")
    public final void setPlaceHolderColor(String color) {
        Intrinsics.checkNotNullParameter(color, "color");
        ((SearchVideoForLynx) this.mView).setPlaceHolderColor(color);
    }

    @Override // com.ss.android.ugc.aweme.xsearch.base.PreloadedLynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void afterPropsUpdated(StylesDiffMap stylesDiffMap) {
        super.afterPropsUpdated(stylesDiffMap);
        C873970YAe c873970YAeLIZJ = C874150YAw.LIZJ(hashCode());
        if (c873970YAeLIZJ != null) {
            c873970YAeLIZJ.LIZ("update_props_end");
        }
    }

    @LynxProp(name = "disableAutoPlayPause")
    public final void setDisableAutoPlayPause(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("disableAutoPlayPause: ");
        sb.append(z);
        C1181120gjT.LIZ("XSearchVideo", StringBuilderCache.release(sb));
        SearchVideoForLynx searchVideoForLynx = (SearchVideoForLynx) this.mView;
        if (searchVideoForLynx != null) {
            searchVideoForLynx.setDisableAutoPlayPause(z);
        }
    }

    @LynxProp(name = "disableAutoPlayStart")
    public final void setDisableAutoPlayStart(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("disableAutoPlayStart: ");
        sb.append(z);
        C1181120gjT.LIZ("XSearchVideo", StringBuilderCache.release(sb));
        SearchVideoForLynx searchVideoForLynx = (SearchVideoForLynx) this.mView;
        if (searchVideoForLynx != null) {
            searchVideoForLynx.setDisableAutoPlayStart(z);
        }
    }

    @LynxProp(name = "logextra")
    public final void setLogExtra(ReadableMap readableMap) {
        if (readableMap != null) {
            SearchVideoForLynx searchVideoForLynx = (SearchVideoForLynx) this.mView;
            HashMap<String, Object> hashMap = readableMap.toHashMap();
            Intrinsics.checkNotNullExpressionValue(hashMap, "toHashMap(...)");
            searchVideoForLynx.setLogExtra(hashMap);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void updatePropertiesInterval(StylesDiffMap stylesDiffMap) {
        C873970YAe c873970YAeLIZJ = C874150YAw.LIZJ(hashCode());
        if (c873970YAeLIZJ != null) {
            c873970YAeLIZJ.LIZ("update_props_start");
        }
        super.updatePropertiesInterval(stylesDiffMap);
    }

    @Override // X.InterfaceC1222520hoF
    public final View onCreateView(Context context) {
        C873970YAe c873970YAeLIZJ = C874150YAw.LIZJ(hashCode());
        if (c873970YAeLIZJ != null) {
            ((LinkedHashMap) c873970YAeLIZJ.LIZ).clear();
        }
        C873970YAe c873970YAeLIZJ2 = C874150YAw.LIZJ(hashCode());
        if (c873970YAeLIZJ2 != null) {
            c873970YAeLIZJ2.LIZ("create_view_start");
        }
        Intrinsics.checkNotNull(context);
        SearchVideoForLynx searchVideoForLynx = new SearchVideoForLynx(context);
        searchVideoForLynx.setLynxBaseUI(this);
        C873970YAe c873970YAeLIZJ3 = C874150YAw.LIZJ(hashCode());
        if (c873970YAeLIZJ3 != null) {
            c873970YAeLIZJ3.LIZ("create_view_end");
        }
        return searchVideoForLynx;
    }

    @LynxUIMethod
    public final void seek(ReadableMap params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("needRecordSeekDuration", Boolean.valueOf(params.getBoolean("need_record_seek_duration", false)));
        ((SearchVideoForLynx) this.mView).LJIILIIL(params.getInt("position", 0), linkedHashMap, params.getBoolean("play", true));
    }

    @LynxProp(name = "aweme")
    public final void setAweme(ReadableMap readableMap) throws Throwable {
        String string;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme: ");
        if (readableMap != null) {
            string = readableMap.getString("aid");
        } else {
            string = null;
        }
        sb.append(string);
        StringBuilderCache.release(sb);
        if (readableMap != null) {
            SearchVideoForLynx searchVideoForLynx = (SearchVideoForLynx) this.mView;
            String json = GsonProtectorUtils.toJson(GsonHolder.LIZIZ().getGson(), readableMap);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            searchVideoForLynx.setAweme(json);
        }
    }

    @LynxProp(name = "awemeindex")
    public void setAwemeIndex(ReadableMap readableMap) throws Throwable {
        C873950YAc.LIZ(this);
        if (readableMap != null && readableMap.getDouble("card_rank", -1.0d) != -1.0d) {
            ((SearchVideoForLynx) this.mView).setAwemeIndex(new C0Y4G((int) readableMap.getDouble("card_rank"), (int) readableMap.getDouble("aweme_index")));
        }
    }

    @LynxProp(name = "btm_info")
    public final void setBtmInfo(ReadableMap readableMap) {
        SearchJson searchJson = SearchJson.LIZ;
        Type type = new TypeToken<SearchBtmInfo>() { // from class: X.0YAT
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        searchJson.getClass();
        SearchBtmInfo searchBtmInfo = (SearchBtmInfo) SearchJson.LIZJ(readableMap, type);
        if (searchBtmInfo != null) {
            ((SearchVideoForLynx) this.mView).setBtmInfo(searchBtmInfo);
        }
    }

    @Override // X.InterfaceC1222520hoF
    public final void setupView(View view) {
        SearchVideoForLynx view2 = (SearchVideoForLynx) view;
        Intrinsics.checkNotNullParameter(view2, "view");
        C873970YAe c873970YAeLIZJ = C874150YAw.LIZJ(hashCode());
        if (c873970YAeLIZJ != null) {
            c873970YAeLIZJ.LIZ("setup_view_start");
        }
        view2.setEventChangeListener(new ALambdaS951S0100000_14(this, 72));
        C873970YAe c873970YAeLIZJ2 = C874150YAw.LIZJ(hashCode());
        if (c873970YAeLIZJ2 != null) {
            c873970YAeLIZJ2.LIZ("setup_view_end");
        }
    }

    @Override // X.InterfaceC873960YAd
    @LynxProp(name = "sessionid")
    public void setSessionId(String str) throws Throwable {
        if (str != null && str.length() != 0) {
            try {
                ((SearchVideoForLynx) this.mView).setSessionId(Integer.parseInt(str));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.vi.lyn55", "sesesid", "java/lang/Exception", ProfileManager.VERSION);
                ((SearchVideoForLynx) this.mView).setSessionId(str);
            }
            C873970YAe c873970YAeLIZJ = C874150YAw.LIZJ(hashCode());
            if (c873970YAeLIZJ != null) {
                c873970YAeLIZJ.LIZIZ = "search-video";
            }
            C873970YAe c873970YAeLIZJ2 = C874150YAw.LIZJ(hashCode());
            if (c873970YAeLIZJ2 != null) {
                int intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str);
                if (intOrNull == null) {
                    intOrNull = -1;
                }
                c873970YAeLIZJ2.LIZJ = intOrNull;
            }
        }
    }

    @LynxUIMethod
    public final void diggAnimate(ReadableMap params) {
        Aweme mAweme;
        DiggLayout diggLayout;
        String aid;
        Intrinsics.checkNotNullParameter(params, "params");
        SearchVideoForLynx searchVideoForLynx = (SearchVideoForLynx) this.mView;
        double d = params.getDouble("x", 0.0d);
        double d2 = params.getDouble("y", 0.0d);
        if (searchVideoForLynx.getMAweme() != null && (mAweme = searchVideoForLynx.getMAweme()) != null && mAweme.getStatus() != null) {
            if (!AccountProxyService.userService().isLogin()) {
                Aweme mAweme2 = searchVideoForLynx.getMAweme();
                if (mAweme2 == null || (aid = mAweme2.getAid()) == null) {
                    aid = "";
                }
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                C0VSS c0vss = new C0VSS();
                c0vss.LIZ.putString("group_id", aid);
                c0vss.LIZ.putString("log_pb", C16EO.LJIJ(aid));
                AccountProxyService.showLogin(currentActivity, "general_search", "click_like", c0vss.LIZ);
                return;
            }
            if (PrivacyPermissionService.LIZIZ.LIZ(searchVideoForLynx.getMAweme()) || (diggLayout = searchVideoForLynx.q) == null) {
                return;
            }
            diggLayout.LIZIZ(UnitUtils.dp2px(d), UnitUtils.dp2px(d2));
        }
    }

    @LynxProp(name = "__control")
    public final void setControl(String str) {
        boolean z;
        List listSplit$default;
        SearchVideoForLynx searchVideoForLynx;
        JSONObject jSONObject;
        SearchVideoForLynx searchVideoForLynx2;
        if (str != null) {
            boolean z2 = false;
            if (str.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"_*_"}, false, 0, 6, (Object) null)) != null && listSplit$default.size() == 3 && 1 != 0) {
                List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"_*_"}, false, 0, 6, (Object) null);
                String str2 = (String) listSplit$default2.get(0);
                int iHashCode = str2.hashCode();
                if (iHashCode != 3443508) {
                    if (iHashCode != 3526264) {
                        if (iHashCode == 106440182 && str2.equals("pause") && (searchVideoForLynx2 = (SearchVideoForLynx) this.mView) != null) {
                            searchVideoForLynx2.LJIJJ();
                            return;
                        }
                        return;
                    }
                    if (!str2.equals("seek")) {
                        return;
                    }
                    try {
                        jSONObject = new JSONObject((String) listSplit$default2.get(1));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.vi.lyn55", "secon10", "java/lang/Exception", ProfileManager.VERSION);
                        jSONObject = new JSONObject();
                    }
                    SearchVideoForLynx searchVideoForLynx3 = (SearchVideoForLynx) this.mView;
                    if (searchVideoForLynx3 == null) {
                        return;
                    }
                    int iOptInt = jSONObject.optInt("position", 0);
                    if (jSONObject.optInt("play") == 1) {
                        z2 = true;
                    }
                    searchVideoForLynx3.LJIILIIL(iOptInt, null, z2);
                    return;
                }
                if (!str2.equals("play") || (searchVideoForLynx = (SearchVideoForLynx) this.mView) == null) {
                    return;
                }
                searchVideoForLynx.LJIJJLI();
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void updateLayoutInfo(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, Rect rect) {
        super.updateLayoutInfo(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, rect);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void updateLayout(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, Rect rect) {
        super.updateLayout(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, rect);
        C873970YAe c873970YAeLIZJ = C874150YAw.LIZJ(hashCode());
        if (c873970YAeLIZJ != null) {
            c873970YAeLIZJ.LIZ("update_layout_end");
        }
    }
}
