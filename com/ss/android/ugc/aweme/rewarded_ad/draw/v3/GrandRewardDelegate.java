package com.ss.android.ugc.aweme.rewarded_ad.draw.v3;

import X.C19818112Zc;
import X.C19OE;
import X.C244800qJ;
import X.C405901bC;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.AdDetailFeedRewardModel;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.DrawAdExtraModel;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.GrandRewardModel;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class GrandRewardDelegate implements JsEventSubscriber {
    public final Function0<Aweme> a;
    public Function0<Unit> b;
    public final Function0<Unit> c;
    public final String d;
    public final GrandRewardModel e;
    public final AtomicBoolean f;
    public final AtomicBoolean g;
    public final AtomicBoolean h;
    public Disposable i;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type DONE;
        public static final Type SHOW;
        public final String specialName;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public final String getSpecialName() {
            return this.specialName;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type("SHOW", 0, "grand_award_show");
            SHOW = type;
            Type type2 = new Type("DONE", 1, "grand_award_done");
            DONE = type2;
            Type[] typeArr = {type, type2};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public Type(String str, int i, String str2) {
            this.specialName = str2;
        }
    }

    public final void LIZIZ(boolean z) {
        AwemeRawAd awemeRawAdLIZIZ;
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        Aweme awemeInvoke = this.a.invoke();
        if (awemeInvoke != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeInvoke);
        } else {
            awemeRawAdLIZIZ = null;
        }
        C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("draw_ad", awemeRawAdLIZIZ, "othershow", null);
        c19818112ZcLJ.LIZLLL("draw_bigaward_pop_done", "refer");
        c19818112ZcLJ.LIZJ(Integer.valueOf(ObjectExtKt.toInt(z)), "is_success");
        c19818112ZcLJ.LJIIIZ();
    }

    public final void LIZJ(boolean z) {
        AwemeRawAd awemeRawAdLIZIZ;
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        Aweme awemeInvoke = this.a.invoke();
        if (awemeInvoke != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeInvoke);
        } else {
            awemeRawAdLIZIZ = null;
        }
        C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("draw_ad", awemeRawAdLIZIZ, "othershow", null);
        c19818112ZcLJ.LIZLLL("draw_bigaward_pop_show", "refer");
        c19818112ZcLJ.LIZJ(Integer.valueOf(ObjectExtKt.toInt(z)), "is_success");
        c19818112ZcLJ.LJIIIZ();
    }

    public final Uri LIZ(Type type) {
        String string;
        Uri.Builder builderBuildUpon = Uri.parse(this.d).buildUpon();
        builderBuildUpon.appendQueryParameter("standalone", ProfileManager.VERSION);
        builderBuildUpon.appendQueryParameter("special_thalia", type.getSpecialName());
        GrandRewardModel grandRewardModel = this.e;
        String string2 = null;
        if (grandRewardModel != null) {
            string = Integer.valueOf(grandRewardModel.getEffectiveInspireTime()).toString();
        } else {
            string = null;
        }
        builderBuildUpon.appendQueryParameter("effective_inspire_time", string);
        GrandRewardModel grandRewardModel2 = this.e;
        if (grandRewardModel2 != null) {
            string2 = Integer.valueOf(grandRewardModel2.getRewardAmount()).toString();
        }
        builderBuildUpon.appendQueryParameter("reward_amount", string2);
        builderBuildUpon.appendQueryParameter("pause_mode", ProfileManager.VERSION);
        builderBuildUpon.appendQueryParameter("block_back_press", ProfileManager.VERSION);
        Uri uriBuild = builderBuildUpon.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }

    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
        String string;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        String eventName = jsEvent.getEventName();
        int iHashCode = eventName.hashCode();
        String string2 = null;
        if (iHashCode != -2093818858) {
            if (iHashCode != 885232853) {
                if (iHashCode == 1093678941 && eventName.equals("on_thalia_real_show_over")) {
                    XReadableMap params = jsEvent.getParams();
                    if (params != null) {
                        string = params.getString("name");
                    } else {
                        string = null;
                    }
                    if (Intrinsics.areEqual(string, Type.SHOW.getSpecialName())) {
                        Function0<Unit> function0 = this.c;
                        if (function0 != null) {
                            function0.invoke();
                            return;
                        }
                        return;
                    }
                    if (!Intrinsics.areEqual(string, Type.DONE.getSpecialName())) {
                        return;
                    }
                    Function0<Unit> function02 = this.b;
                    if (function02 != null) {
                        function02.invoke();
                    }
                    this.b = null;
                    return;
                }
                return;
            }
            if (!eventName.equals("on_thalia_skip_show")) {
                return;
            }
            XReadableMap params2 = jsEvent.getParams();
            if (params2 != null) {
                string2 = params2.getString("name");
            }
            if (!Intrinsics.areEqual(string2, Type.SHOW.getSpecialName())) {
                return;
            }
            LIZJ(false);
            return;
        }
        if (!eventName.equals("on_thalia_real_show")) {
            return;
        }
        XReadableMap params3 = jsEvent.getParams();
        if (params3 != null) {
            string2 = params3.getString("name");
        }
        if (Intrinsics.areEqual(string2, Type.SHOW.getSpecialName())) {
            this.f.set(true);
            LIZJ(true);
        } else {
            if (!Intrinsics.areEqual(string2, Type.DONE.getSpecialName()) || this.h.getAndSet(true)) {
                return;
            }
            LIZIZ(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GrandRewardDelegate(C19OE rewardInfo, Function0<? extends Aweme> awemeProvider, Function0<Unit> function0, Function0<Unit> function02) {
        String strLIZ;
        DrawAdExtraModel extra;
        Intrinsics.checkNotNullParameter(rewardInfo, "rewardInfo");
        Intrinsics.checkNotNullParameter(awemeProvider, "awemeProvider");
        this.a = awemeProvider;
        this.b = function0;
        this.c = function02;
        Map<String, C405901bC> map = rewardInfo.LIZLLL;
        GrandRewardModel grandReward = null;
        if (map != null) {
            strLIZ = C244800qJ.LIZ("grand_modal", map);
        } else {
            strLIZ = null;
        }
        this.d = strLIZ;
        AdDetailFeedRewardModel adDetailFeedRewardModel = rewardInfo.LIZ;
        if (adDetailFeedRewardModel != null && (extra = adDetailFeedRewardModel.getExtra()) != null) {
            grandReward = extra.getGrandReward();
        }
        this.e = grandReward;
        this.f = new AtomicBoolean(false);
        this.g = new AtomicBoolean(false);
        this.h = new AtomicBoolean(false);
        EventCenter.registerJsEventSubscriber("on_thalia_real_show", this);
        EventCenter.registerJsEventSubscriber("on_thalia_skip_show", this);
        EventCenter.registerJsEventSubscriber("on_thalia_real_show_over", this);
    }
}
