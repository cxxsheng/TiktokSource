package com.bytedance.ies.ugc.aweme.hangout.feed.vh.provider;

import X.AnonymousClass0326;
import X.C105Y;
import X.C14M7;
import X.C14M8;
import X.C14MK;
import X.InterfaceC20295814Mv;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.aweme.hangout.feed.config.FeedScene;
import com.bytedance.ies.ugc.aweme.hangout.utils.HangoutUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.net.CronetDepeendAdapter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS565S0200000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* loaded from: classes36.dex */
public final class DefaultCoverOperator implements InterfaceC20295814Mv {
    public final Map<String, AnonymousClass0326> a = new LinkedHashMap();
    public final List<String> b = new ArrayList();

    @Override // X.InterfaceC20295814Mv
    public final void Wc1(FeedScene scene, Aweme aweme, int i) {
        Intrinsics.checkNotNullParameter(scene, "scene");
    }

    @Override // X.InterfaceC20295814Mv
    public final void a8() {
        ((ArrayList) this.b).clear();
    }

    @Override // X.InterfaceC20295814Mv
    public final void bl0(Aweme aweme, Integer num) {
        if (aweme == null) {
            return;
        }
        C105Y.LIZIZ(this, new ALambdaS565S0200000_40(num, aweme, 3));
        this.a.put(aweme.getAid(), new AnonymousClass0326(System.currentTimeMillis()));
    }

    @Override // X.InterfaceC20295814Mv
    public final void XF0(C14M8 c14m8, Aweme aweme, Integer num) {
        LIZ(c14m8, aweme, num);
    }

    @Override // X.InterfaceC20295814Mv
    public final void a21(C14M8 c14m8, Aweme aweme, Integer num) {
        LIZ(c14m8, aweme, num);
    }

    @Override // X.InterfaceC20295814Mv
    public final void ln0(C14M8 c14m8, Aweme aweme, Integer num) {
        LIZ(c14m8, aweme, num);
    }

    public final void LIZ(C14M8 c14m8, Aweme aweme, Integer num) {
        FeedScene feedScene;
        String str;
        int i;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        int iIntValue5;
        long jCurrentTimeMillis;
        String str2;
        int iIntValue6;
        int iIntValue7;
        FeedScene.ID id;
        Integer num2;
        Long l;
        Integer num3;
        Integer num4;
        Integer num5;
        Integer num6;
        Integer num7;
        if (aweme == null) {
            return;
        }
        if (c14m8 != null) {
            feedScene = c14m8.LJII;
            str = c14m8.LIZ;
        } else {
            feedScene = null;
            str = null;
        }
        AnonymousClass0326 anonymousClass0326Remove = this.a.remove(aweme.getAid());
        if (anonymousClass0326Remove == null) {
            return;
        }
        C105Y.LIZIZ(this, new ALambdaS565S0200000_40(num, aweme, 4));
        int i2 = !((ArrayList) this.b).contains(aweme.getAid()) ? 1 : 0;
        int iLJFF = HangoutUtilsKt.LJFF(aweme);
        IntRange intRange = new IntRange(0, 4);
        if (num != null && intRange.contains(num.intValue()) && i2 != 0 && iLJFF != 1) {
            i = 1;
        } else {
            i = 0;
        }
        if (c14m8 != null && (num7 = c14m8.LJI) != null) {
            iIntValue = num7.intValue();
        } else {
            iIntValue = 1;
        }
        String str3 = "";
        if (str == null) {
            str = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        if (c14m8 != null && (num6 = c14m8.LIZLLL) != null) {
            iIntValue2 = num6.intValue();
        } else {
            iIntValue2 = 0;
        }
        sb.append(iIntValue2);
        sb.append('*');
        if (c14m8 != null && (num5 = c14m8.LJ) != null) {
            iIntValue3 = num5.intValue();
        } else {
            iIntValue3 = 0;
        }
        sb.append(iIntValue3);
        String resolution = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        if (c14m8 != null && (num4 = c14m8.LIZIZ) != null) {
            iIntValue4 = num4.intValue();
        } else {
            iIntValue4 = 0;
        }
        sb2.append(iIntValue4);
        sb2.append('*');
        if (c14m8 != null && (num3 = c14m8.LIZJ) != null) {
            iIntValue5 = num3.intValue();
        } else {
            iIntValue5 = 0;
        }
        sb2.append(iIntValue5);
        String containerSize = StringBuilderCache.release(sb2);
        if (c14m8 != null && (l = c14m8.LJIIIIZZ) != null && l.longValue() > 0) {
            jCurrentTimeMillis = l.longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        long j = jCurrentTimeMillis - anonymousClass0326Remove.LIZ;
        int i3 = CronetDepeendAdapter.LJIIJ;
        if (c14m8 == null || (str2 = c14m8.LJIIIZ) == null) {
            str2 = "";
        }
        int i4 = -1;
        if (num != null) {
            iIntValue6 = num.intValue();
        } else {
            iIntValue6 = -1;
        }
        if (c14m8 != null && (num2 = c14m8.LJFF) != null) {
            iIntValue7 = num2.intValue();
        } else {
            iIntValue7 = 1;
        }
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        Intrinsics.checkNotNullParameter(containerSize, "containerSize");
        if (feedScene != null && (id = feedScene.LIZ) != null) {
            i4 = C14M7.LIZ[id.ordinal()];
        }
        if (i4 == 2) {
            str3 = "homepage_hangout";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (feedScene != null) {
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            C14MK.LIZIZ(eventMapBuilderNewBuilder, feedScene, aweme);
        }
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, str3);
        eventMapBuilderNewBuilder.appendParam("status", iIntValue);
        eventMapBuilderNewBuilder.appendParam("url", str);
        eventMapBuilderNewBuilder.appendParam("container_size", containerSize);
        eventMapBuilderNewBuilder.appendParam("resolution", resolution);
        eventMapBuilderNewBuilder.appendParam("container_size", containerSize);
        eventMapBuilderNewBuilder.appendParam("duration", j);
        eventMapBuilderNewBuilder.appendParam("duration", j);
        eventMapBuilderNewBuilder.appendParam("error_code", GeckoXAdapter.INVALID_BUCKET_ID);
        eventMapBuilderNewBuilder.appendParam("error_desc", str2);
        eventMapBuilderNewBuilder.appendParam("internet_speed", i3);
        eventMapBuilderNewBuilder.appendParam("is_occupied", iLJFF);
        eventMapBuilderNewBuilder.appendParam("is_first_screen", i);
        eventMapBuilderNewBuilder.appendParam("is_first_load", i2);
        eventMapBuilderNewBuilder.appendParam("show_order", iIntValue6);
        eventMapBuilderNewBuilder.appendParam("image_origin", iIntValue7);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hangout_card_cover_load", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.hangout.utils.HangoutMob", "com.bytedance.ies.ugc.aweme.hangout.utils.HangoutMob", "mobHangoutCardCoverLoad", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/bytedance/ies/ugc/aweme/hangout/feed/config/FeedScene;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;IIIIII)V", "0");
        ((ArrayList) this.b).add(aweme.getAid());
    }
}
