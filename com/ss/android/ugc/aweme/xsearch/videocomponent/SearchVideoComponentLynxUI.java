package com.ss.android.ugc.aweme.xsearch.videocomponent;

import O.O;
import X.AbstractC892640YtH;
import X.C0Y4G;
import X.C1181130gjU;
import X.C865370XqO;
import X.C865810Xr6;
import X.C865830Xr8;
import X.C872130Y3c;
import X.C872220Y3l;
import X.C873970YAe;
import X.C874150YAw;
import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.GestureDetectorCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.StylesDiffMap;
import com.lynx.tasm.event.LynxEventDetail;
import com.ss.android.ugc.aweme.base.module.player.newplayer.SPlayerModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import com.ss.android.ugc.aweme.search.components.model.SearchBtmInfo;
import com.ss.android.ugc.aweme.search.op.utils.SearchJson;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.ss.android.ugc.aweme.xsearch.base.PreloadedLynxUI;
import com.ss.android.ugc.aweme.xsearch.videocomponent.SearchVideoComponentFrameLayout;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS957S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchVideoComponentLynxUI extends PreloadedLynxUI<SearchVideoComponentFrameLayout> {
    public static final Lazy<Set<String>> e = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(628));
    public final LynxContext a;
    public final C872220Y3l b;
    public long c;
    public final Lazy d;

    @Override // X.InterfaceC1222520hoF
    public final String searchTagName() {
        return "search-video-component";
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void measure() {
        super.measure();
    }

    public final C873970YAe LIZ() {
        return C874150YAw.LIZJ(hashCode());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final JSONObject getPlatformCustomInfo() {
        return ((SearchVideoComponentFrameLayout) getView()).getCustomInfo();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void destroy() {
        super.destroy();
        C1181130gjU.LIZ("XSearchVideoComponent", "[LynxUIMethod][destroy]");
        this.mView.getClass();
        C874150YAw.LIZ.remove(Integer.valueOf(hashCode()));
    }

    @LynxUIMethod
    public final void pause() {
        C865370XqO c865370XqOLIZIZ;
        QLiveData<Unit> qLiveData;
        C1181130gjU.LIZ("XSearchVideoComponent", "[LynxUIMethod][pause]");
        C872130Y3c c872130Y3c = ((SearchVideoComponentFrameLayout) this.mView).b;
        if (c872130Y3c != null && (c865370XqOLIZIZ = c872130Y3c.LIZIZ()) != null && (qLiveData = c865370XqOLIZIZ.x) != null) {
            qLiveData.setValue(Unit.INSTANCE);
        }
    }

    @LynxUIMethod
    public final void play() {
        C865370XqO c865370XqOLIZIZ;
        QLiveData<Unit> qLiveData;
        C1181130gjU.LIZ("XSearchVideoComponent", "[LynxUIMethod][play]");
        C872130Y3c c872130Y3c = ((SearchVideoComponentFrameLayout) this.mView).b;
        if (c872130Y3c != null && (c865370XqOLIZIZ = c872130Y3c.LIZIZ()) != null && (qLiveData = c865370XqOLIZIZ.A) != null) {
            qLiveData.setValue(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            r7 = this;
            com.lynx.tasm.behavior.LynxContext r0 = r7.a
            r4 = 0
            if (r0 == 0) goto L85
            java.util.HashMap r1 = r0.getContextData()
            if (r1 == 0) goto L85
            java.lang.String r0 = "__search_card_context__"
            java.lang.Object r6 = r1.get(r0)
        L11:
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext
            if (r0 == 0) goto L87
            r5 = r6
            com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext r5 = (com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext) r5
            if (r5 == 0) goto L87
            com.ss.android.ugc.aweme.search.dynamic.core.ability.SearchAbilityDispatcher r2 = r5.f12103m
            java.util.List r0 = r2.LJI()
            java.util.Iterator r1 = r0.iterator()
        L24:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L83
            java.lang.Object r3 = r1.next()
            boolean r0 = r3 instanceof X.C872220Y3l
            if (r0 == 0) goto L24
        L32:
            boolean r0 = r3 instanceof X.C872220Y3l
            if (r0 != 0) goto L7e
            r3 = r4
        L37:
            X.0Y3l r0 = r7.b
            r2.LJIIJJI(r0)
            java.lang.String r2 = "OK"
        L3e:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[setupRecycleAbility] "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = " searchCardContext:"
            r1.append(r0)
            int r0 = r6.hashCode()
            r1.append(r0)
            java.lang.String r0 = " dynamicCardContext:"
            r1.append(r0)
            int r0 = r5.hashCode()
            r1.append(r0)
            java.lang.String r0 = " a:"
            r1.append(r0)
            if (r3 == 0) goto L71
            int r0 = r3.hashCode()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
        L71:
            r1.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "XSearchVideoComponent"
            X.C1181130gjU.LIZ(r0, r1)
            return
        L7e:
            if (r3 == 0) goto L37
            java.lang.String r2 = "alreadyRegistered"
            goto L3e
        L83:
            r3 = r4
            goto L32
        L85:
            r6 = r4
            goto L11
        L87:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "current Context not be null!! context:"
            r1.append(r0)
            com.lynx.tasm.behavior.LynxContext r0 = r7.a
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xsearch.videocomponent.SearchVideoComponentLynxUI.LIZIZ():void");
    }

    @Override // com.ss.android.ugc.aweme.xsearch.base.PreloadedLynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void afterPropsUpdated(StylesDiffMap stylesDiffMap) {
        super.afterPropsUpdated(stylesDiffMap);
        C873970YAe c873970YAeLIZ = LIZ();
        if (c873970YAeLIZ != null) {
            c873970YAeLIZ.LIZ("update_props_end");
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void updatePropertiesInterval(StylesDiffMap stylesDiffMap) {
        C873970YAe c873970YAeLIZ = LIZ();
        if (c873970YAeLIZ != null) {
            c873970YAeLIZ.LIZ("update_props_start");
        }
        super.updatePropertiesInterval(stylesDiffMap);
    }

    @LynxProp(name = "autoplay")
    public final void setAutoPlay(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setAutoPlay] autoPlay:");
        sb.append(z);
        C1181130gjU.LIZ("XSearchVideoComponent", StringBuilderCache.release(sb));
        ((SearchVideoComponentFrameLayout) this.mView).setAutoPlay(z);
    }

    @LynxProp(name = "showguide")
    public final void setGuide(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setGuide] showGuide:");
        sb.append(z);
        C1181130gjU.LIZ("XSearchVideoComponent", StringBuilderCache.release(sb));
        ((SearchVideoComponentFrameLayout) this.mView).setGuide(z);
    }

    @LynxProp(name = "muted")
    public final void setMuted(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setMuted] muted:");
        sb.append(z);
        C1181130gjU.LIZ("XSearchVideoComponent", StringBuilderCache.release(sb));
        ((SearchVideoComponentFrameLayout) this.mView).setMuted(z);
    }

    @LynxProp(name = "playbackRate")
    public final void setPlaybackRate(float f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setPlaybackRate] playbackRate:");
        sb.append(f);
        C1181130gjU.LIZ("XSearchVideoComponent", StringBuilderCache.release(sb));
        ((SearchVideoComponentFrameLayout) this.mView).setPlaybackRate(f);
    }

    @LynxProp(name = "poster")
    public final void setPoster(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setPoster] poster:");
        sb.append(str);
        C1181130gjU.LIZ("XSearchVideoComponent", StringBuilderCache.release(sb));
        ((SearchVideoComponentFrameLayout) this.mView).setPoster(str);
    }

    @LynxProp(name = "showprogressbar")
    public final void setProgressBar(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setProgressBar] showProgressBar:");
        sb.append(z);
        C1181130gjU.LIZ("XSearchVideoComponent", StringBuilderCache.release(sb));
        ((SearchVideoComponentFrameLayout) this.mView).setProgressBar(z);
    }

    @LynxProp(name = "repeat")
    public final void setRepeat(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setRepeat] repeat:");
        sb.append(z);
        C1181130gjU.LIZ("XSearchVideoComponent", StringBuilderCache.release(sb));
        ((SearchVideoComponentFrameLayout) this.mView).setRepeat(z);
    }

    @LynxProp(name = "watchedmonitor")
    public final void setWatchedMonitor(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setWatchedMonitor] watchedMonitor:");
        sb.append(z);
        C1181130gjU.LIZ("XSearchVideoComponent", StringBuilderCache.release(sb));
        ((SearchVideoComponentFrameLayout) this.mView).setWatchedMonitor(z);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0Y3l] */
    public SearchVideoComponentLynxUI(LynxContext lynxContext) {
        super(lynxContext);
        this.a = lynxContext;
        final ALambdaS852S0100000_21 aLambdaS852S0100000_21 = new ALambdaS852S0100000_21(this, 1126);
        this.b = new AbstractC892640YtH(aLambdaS852S0100000_21) { // from class: X.0Y3l
            public final Function0<SearchVideoComponentFrameLayout> c;
            public final String d;

            @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
            public final String getName() {
                return this.d;
            }

            @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
            public final void onViewRecycled() throws JSONException {
                Integer numValueOf;
                SearchVideoComponentFrameLayout searchVideoComponentFrameLayoutInvoke = this.c.invoke();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[onViewRecycled] view:");
                if (searchVideoComponentFrameLayoutInvoke != null) {
                    numValueOf = Integer.valueOf(searchVideoComponentFrameLayoutInvoke.hashCode());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                C1181130gjU.LIZ("RecycleAbility", StringBuilderCache.release(sb));
                if (searchVideoComponentFrameLayoutInvoke != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[onViewRecycled] sPlayerBind:");
                    sb2.append(searchVideoComponentFrameLayoutInvoke.l);
                    sb2.append(' ');
                    sb2.append(searchVideoComponentFrameLayoutInvoke.getLogMsgIdentifier());
                    C1181130gjU.LIZ("SearchVideoComponentFl", StringBuilderCache.release(sb2));
                    if (searchVideoComponentFrameLayoutInvoke.l) {
                        searchVideoComponentFrameLayoutInvoke.l = false;
                        searchVideoComponentFrameLayoutInvoke.a.unbind(SPlayerModule.class);
                        searchVideoComponentFrameLayoutInvoke.f13739m = Boolean.TRUE;
                    }
                }
            }

            {
                Intrinsics.checkNotNullParameter(aLambdaS852S0100000_21, "view");
                this.c = aLambdaS852S0100000_21;
                this.d = "search-video-component";
            }
        };
        this.c = -1L;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 1125));
    }

    @LynxUIMethod
    public final void diggAnimate(ReadableMap params) {
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[LynxUIMethod][diggAnimate] params:");
        sb.append(params);
        C1181130gjU.LIZ("XSearchVideoComponent", StringBuilderCache.release(sb));
        params.getDouble("x", 0.0d);
        params.getDouble("y", 0.0d);
        this.mView.getClass();
    }

    @Override // X.InterfaceC1222520hoF
    public final View onCreateView(Context context) {
        C873970YAe c873970YAeLIZ = LIZ();
        if (c873970YAeLIZ != null) {
            ((LinkedHashMap) c873970YAeLIZ.LIZ).clear();
        }
        C873970YAe c873970YAeLIZ2 = LIZ();
        if (c873970YAeLIZ2 != null) {
            c873970YAeLIZ2.LIZ("create_view_start");
        }
        Intrinsics.checkNotNull(context);
        SearchVideoComponentFrameLayout searchVideoComponentFrameLayout = new SearchVideoComponentFrameLayout(context);
        searchVideoComponentFrameLayout.setLynxBaseUI(this);
        C873970YAe c873970YAeLIZ3 = LIZ();
        if (c873970YAeLIZ3 != null) {
            c873970YAeLIZ3.LIZ("create_view_end");
        }
        return searchVideoComponentFrameLayout;
    }

    @LynxProp(name = "awemeindex")
    public final void setAwemeIndex(ReadableMap readableMap) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setAwemeIndex] awemeIndex:");
        sb.append(readableMap);
        C1181130gjU.LIZ("XSearchVideoComponent", StringBuilderCache.release(sb));
        if (readableMap != null && readableMap.getDouble("card_rank", -1.0d) != -1.0d) {
            ((SearchVideoComponentFrameLayout) this.mView).setAwemeIndex(new C0Y4G((int) readableMap.getDouble("card_rank"), (int) readableMap.getDouble("aweme_index")));
        }
        LIZIZ();
    }

    @LynxProp(name = "cachekey")
    public final void setCacheKey(String cacheKey) {
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setCacheKey] cacheKey:");
        sb.append(cacheKey);
        C1181130gjU.LIZ("XSearchVideoComponent", StringBuilderCache.release(sb));
        ((SearchVideoComponentFrameLayout) this.mView).setCacheKey(cacheKey);
    }

    @LynxProp(name = "logextra")
    public final void setLogExtra(ReadableMap readableMap) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setLogExtra] logExtra:");
        if (readableMap != null) {
            numValueOf = Integer.valueOf(readableMap.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        C1181130gjU.LIZ("XSearchVideoComponent", StringBuilderCache.release(sb));
        if (readableMap != null) {
            SearchVideoComponentFrameLayout searchVideoComponentFrameLayout = (SearchVideoComponentFrameLayout) this.mView;
            HashMap<String, Object> mapAsHashMap = readableMap.asHashMap();
            Intrinsics.checkNotNullExpressionValue(mapAsHashMap, "asHashMap(...)");
            searchVideoComponentFrameLayout.setLogExtra(mapAsHashMap);
        }
    }

    @LynxProp(name = "objectfit")
    public final void setObjectFit(String objectFit) {
        Intrinsics.checkNotNullParameter(objectFit, "objectFit");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setObjectFit] objectFit:");
        sb.append(objectFit);
        C1181130gjU.LIZ("XSearchVideoComponent", StringBuilderCache.release(sb));
        ((SearchVideoComponentFrameLayout) this.mView).setObjectFit(objectFit);
    }

    @Override // X.InterfaceC1222520hoF
    public final void setupView(View view) {
        SearchVideoComponentFrameLayout view2 = (SearchVideoComponentFrameLayout) view;
        Intrinsics.checkNotNullParameter(view2, "view");
        C873970YAe c873970YAeLIZ = LIZ();
        if (c873970YAeLIZ != null) {
            c873970YAeLIZ.LIZ("setup_view_start");
        }
        view2.setEventChangeListener(new ALambdaS957S0100000_20(this, 26));
        C873970YAe c873970YAeLIZ2 = LIZ();
        if (c873970YAeLIZ2 != null) {
            c873970YAeLIZ2.LIZ("setup_view_end");
        }
    }

    @LynxUIMethod
    public final void seek(ReadableMap params) {
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[LynxUIMethod][seek] params:");
        sb.append(params);
        C1181130gjU.LIZ("XSearchVideoComponent", StringBuilderCache.release(sb));
        int i = params.getInt("position", 0);
        boolean z = params.getBoolean("play", true);
        SearchVideoComponentFrameLayout searchVideoComponentFrameLayout = (SearchVideoComponentFrameLayout) this.mView;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("needRecordSeekDuration", Boolean.valueOf(params.getBoolean("need_record_seek_duration", false)));
        searchVideoComponentFrameLayout.LIZJ(i, linkedHashMap, z);
    }

    @LynxProp(name = "aweme")
    public final void setAweme(ReadableMap readableMap) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setAweme] aweme:");
        String string = null;
        if (readableMap != null) {
            numValueOf = Integer.valueOf(readableMap.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" aid:");
        if (readableMap != null) {
            string = readableMap.getString("aid");
        }
        sb.append(string);
        C1181130gjU.LIZ("XSearchVideoComponent", StringBuilderCache.release(sb));
        if (readableMap != null) {
            SearchVideoComponentFrameLayout searchVideoComponentFrameLayout = (SearchVideoComponentFrameLayout) this.mView;
            String json = GsonProtectorUtils.toJson(GsonHolder.LIZIZ().getGson(), readableMap);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            searchVideoComponentFrameLayout.setAweme(json);
        }
        LIZIZ();
    }

    @LynxProp(name = "btm_info")
    public final void setBtmInfo(ReadableMap readableMap) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setBtmInfo] btmInfoMap:");
        if (readableMap != null) {
            numValueOf = Integer.valueOf(readableMap.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        C1181130gjU.LIZ("XSearchVideoComponent", StringBuilderCache.release(sb));
        SearchJson searchJson = SearchJson.LIZ;
        Type type = new TypeToken<SearchBtmInfo>() { // from class: X.0YAU
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        searchJson.getClass();
        SearchBtmInfo searchBtmInfo = (SearchBtmInfo) SearchJson.LIZJ(readableMap, type);
        if (searchBtmInfo != null) {
            ((SearchVideoComponentFrameLayout) this.mView).setBtmInfo(searchBtmInfo);
        }
    }

    @LynxProp(name = "componentdata")
    public final void setComponentData(ReadableMap readableMap) {
        C865830Xr8 c865830Xr8LIZ;
        Integer numValueOf = null;
        if (readableMap == null) {
            c865830Xr8LIZ = null;
        } else {
            try {
                c865830Xr8LIZ = C865810Xr6.LIZ(readableMap);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.xs.videocomponent.SearchVideoComponentLynxUI", "setComponentData", "java/lang/Exception", ProfileManager.VERSION);
                C1181130gjU.LIZIZ("XSearchVideoComponent", "[setComponentData] error:" + e2.getMessage(), e2);
                return;
            }
        }
        StringBuilder sb = new StringBuilder("[setComponentData] config:");
        if (c865830Xr8LIZ != null) {
            numValueOf = Integer.valueOf(c865830Xr8LIZ.hashCode());
        }
        sb.append(numValueOf);
        sb.append(" componentData:");
        sb.append(readableMap);
        C1181130gjU.LIZ("XSearchVideoComponent", sb.toString());
        if (c865830Xr8LIZ != null) {
            ((SearchVideoComponentFrameLayout) this.mView).setComponentData(c865830Xr8LIZ);
        }
    }

    @LynxProp(name = "sessionid")
    public final void setSessionId(String str) throws NumberFormatException {
        C1181130gjU.LIZ("XSearchVideoComponent", O.C("[setSessionId] sessionId:", str));
        if (str != null && str.length() != 0) {
            try {
                ((SearchVideoComponentFrameLayout) this.mView).setSessionId(Integer.parseInt(str));
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.xs.videocomponent.SearchVideoComponentLynxUI", "sesesid", "java/lang/Exception", ProfileManager.VERSION);
                ((SearchVideoComponentFrameLayout) this.mView).setSessionId(str);
            }
            C873970YAe c873970YAeLIZ = LIZ();
            if (c873970YAeLIZ != null) {
                c873970YAeLIZ.LIZIZ = "search-video-component";
            }
            C873970YAe c873970YAeLIZ2 = LIZ();
            if (c873970YAeLIZ2 != null) {
                int intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str);
                if (intOrNull == null) {
                    intOrNull = -1;
                }
                c873970YAeLIZ2.LIZJ = intOrNull;
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI, com.lynx.tasm.behavior.event.EventTarget
    public final boolean dispatchEvent(LynxEventDetail lynxEventDetail) {
        SearchVideoComponentFrameLayout searchVideoComponentFrameLayout;
        MotionEvent motionEvent;
        Boolean boolValueOf;
        Integer numValueOf;
        Integer numValueOf2;
        if ((!SearchIterationCodeSettings.LIZIZ("fix_recall_splayer")) && (searchVideoComponentFrameLayout = (SearchVideoComponentFrameLayout) this.mView) != null && Intrinsics.areEqual(searchVideoComponentFrameLayout.getShowRecall(), Boolean.TRUE)) {
            String string = null;
            if (lynxEventDetail != null) {
                motionEvent = lynxEventDetail.getMotionEvent();
            } else {
                motionEvent = null;
            }
            GestureDetectorCompat gestureDetectorCompat = (GestureDetectorCompat) this.d.getValue();
            if (motionEvent != null && gestureDetectorCompat != null) {
                boolValueOf = Boolean.valueOf(gestureDetectorCompat.onTouchEvent(motionEvent));
            } else {
                boolValueOf = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[dispatchEvent] r:");
            sb.append(boolValueOf);
            sb.append(" gestureDetector:");
            if (gestureDetectorCompat != null) {
                numValueOf = Integer.valueOf(gestureDetectorCompat.hashCode());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(" motionEvent:");
            if (motionEvent != null) {
                numValueOf2 = Integer.valueOf(motionEvent.hashCode());
            } else {
                numValueOf2 = null;
            }
            sb.append(numValueOf2);
            sb.append(' ');
            if (motionEvent != null) {
                string = motionEvent.toString();
            }
            sb.append(string);
            C1181130gjU.LIZ("XSearchVideoComponent", StringBuilderCache.release(sb));
            if (boolValueOf == null) {
                return false;
            }
            return boolValueOf.booleanValue();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[dispatchEvent] event:");
        sb2.append(lynxEventDetail);
        C1181130gjU.LIZ("XSearchVideoComponent", StringBuilderCache.release(sb2));
        return true;
    }

    @LynxProp(name = "__control")
    public final void setControl(String str) {
        boolean z;
        List listSplit$default;
        SearchVideoComponentFrameLayout searchVideoComponentFrameLayout;
        C872130Y3c c872130Y3c;
        C865370XqO c865370XqOLIZIZ;
        QLiveData<Unit> qLiveData;
        JSONObject jSONObject;
        SearchVideoComponentFrameLayout searchVideoComponentFrameLayout2;
        C872130Y3c c872130Y3c2;
        C865370XqO c865370XqOLIZIZ2;
        QLiveData<Unit> qLiveData2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setControl] control:");
        sb.append(str);
        C1181130gjU.LIZ("XSearchVideoComponent", StringBuilderCache.release(sb));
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
                        if (iHashCode == 106440182 && str2.equals("pause") && (searchVideoComponentFrameLayout2 = (SearchVideoComponentFrameLayout) this.mView) != null && (c872130Y3c2 = searchVideoComponentFrameLayout2.b) != null && (c865370XqOLIZIZ2 = c872130Y3c2.LIZIZ()) != null && (qLiveData2 = c865370XqOLIZIZ2.x) != null) {
                            qLiveData2.setValue(Unit.INSTANCE);
                            return;
                        }
                        return;
                    }
                    if (!str2.equals("seek")) {
                        return;
                    }
                    try {
                        jSONObject = new JSONObject((String) listSplit$default2.get(1));
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.xs.videocomponent.SearchVideoComponentLynxUI", "secon10", "java/lang/Exception", ProfileManager.VERSION);
                        jSONObject = new JSONObject();
                    }
                    SearchVideoComponentFrameLayout searchVideoComponentFrameLayout3 = (SearchVideoComponentFrameLayout) this.mView;
                    if (searchVideoComponentFrameLayout3 == null) {
                        return;
                    }
                    int iOptInt = jSONObject.optInt("position", 0);
                    if (jSONObject.optInt("play") == 1) {
                        z2 = true;
                    }
                    searchVideoComponentFrameLayout3.LIZJ(iOptInt, null, z2);
                    return;
                }
                if (!str2.equals("play") || (searchVideoComponentFrameLayout = (SearchVideoComponentFrameLayout) this.mView) == null || (c872130Y3c = searchVideoComponentFrameLayout.b) == null || (c865370XqOLIZIZ = c872130Y3c.LIZIZ()) == null || (qLiveData = c865370XqOLIZIZ.A) == null) {
                    return;
                }
                qLiveData.setValue(Unit.INSTANCE);
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void updateLayout(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, Rect rect) {
        super.updateLayout(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, rect);
        C873970YAe c873970YAeLIZ = LIZ();
        if (c873970YAeLIZ != null) {
            c873970YAeLIZ.LIZ("update_layout_end");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateLayout width=");
        sb.append(i3);
        sb.append("; height=");
        sb.append(i4);
        C1181130gjU.LIZJ("XSearchVideoComponent", StringBuilderCache.release(sb));
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void updateLayoutInfo(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, Rect rect) {
        super.updateLayoutInfo(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, rect);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("width=");
        sb.append(i3);
        sb.append("; height=");
        sb.append(i4);
        C1181130gjU.LIZJ("XSearchVideoComponent", StringBuilderCache.release(sb));
    }
}
