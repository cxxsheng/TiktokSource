package kotlin.jvm.internal;

import X.C1369250lcu;
import X.C1369280lcx;
import X.C1369300lcz;
import X.C1369390ld8;
import X.C1406900mbd;
import X.C430810Go8;
import android.view.View;
import com.bytedance.als.ui.state.UIEvent;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.closefriends.MomentPageEnterParamsBuilder;
import com.ss.android.ugc.aweme.closefriends.notes.MomentNotesCompatible;
import com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesThemeVideoServerInfo;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Mob;
import com.ss.android.ugc.aweme.shortvideo.beauty.BeautifySegmentInfo;
import com.ss.android.ugc.aweme.tools.beauty.service.impl.RecordBeautyBuriedManager;
import com.ss.android.ugc.aweme.tools.infini.filter.feature.model.FilterConfig;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes24.dex */
public class ALambdaS53S0210000_29 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS53S0210000_29 aLambdaS53S0210000_29, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = C430810Go8.LIZ(((RecordBeautyBuriedManager) aLambdaS53S0210000_29.l1).LIZ);
        eventMapBuilderLIZ.appendParam("is_changed", aLambdaS53S0210000_29.z2 ? 1 : 0);
        eventMapBuilderLIZ.appendParam(((BeautifySegmentInfo) aLambdaS53S0210000_29.l0).getBeautyParams());
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS53S0210000_29 aLambdaS53S0210000_29, Object obj) {
        View view;
        MomentPageEnterParamsBuilder MomentPageEnterParamsBuilder = (MomentPageEnterParamsBuilder) obj;
        Intrinsics.checkNotNullParameter(MomentPageEnterParamsBuilder, "$this$MomentPageEnterParamsBuilder");
        MomentPageEnterParamsBuilder.setEnterFrom("my_notes_cell");
        MomentPageEnterParamsBuilder.setNeedFrameHolder(Boolean.TRUE);
        MomentPageEnterParamsBuilder.setViewToAnim((View) aLambdaS53S0210000_29.l0);
        C1406900mbd c1406900mbd = ((MomentNotesCompatible) aLambdaS53S0210000_29.l1).LIZLLL;
        View view2 = null;
        if (c1406900mbd != null) {
            view = c1406900mbd.LJFF;
        } else {
            view = null;
        }
        MomentPageEnterParamsBuilder.setViewToAnimAvatar(view);
        C1406900mbd c1406900mbd2 = ((MomentNotesCompatible) aLambdaS53S0210000_29.l1).LIZLLL;
        if (c1406900mbd2 != null) {
            view2 = c1406900mbd2.LJI;
        }
        MomentPageEnterParamsBuilder.setViewToAnimContent(view2);
        MomentPageEnterParamsBuilder.setShowShareAnimEnter(true);
        MomentPageEnterParamsBuilder.setShowShareAnimExit(true);
        MomentPageEnterParamsBuilder.setEnterType("camera");
        MomentPageEnterParamsBuilder.setPreviousPage("message");
        MomentPageEnterParamsBuilder.setClickEntryTimeStamp(System.currentTimeMillis());
        MomentPageEnterParamsBuilder.setLandingToNotesTab(true);
        MomentPageEnterParamsBuilder.setMyNotesCellPublish(aLambdaS53S0210000_29.z2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS53S0210000_29 aLambdaS53S0210000_29, Object obj) {
        String enterMethod;
        String strLJJIIZI;
        int i;
        Mob mob;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_method", ((MemoriesPlayerMob.MultiSelectMethod) aLambdaS53S0210000_29.l1).getMethod());
        LaunchConfig launchConfig = (LaunchConfig) aLambdaS53S0210000_29.l0;
        List<MemoriesThemeVideoServerInfo> themeVideoInfo = null;
        if (launchConfig != null && (mob = launchConfig.getMob()) != null) {
            enterMethod = mob.getEnterMethod();
        } else {
            enterMethod = null;
        }
        creativeMobEvent.appendParam("flashback_enter_method", enterMethod);
        LaunchConfig launchConfig2 = (LaunchConfig) aLambdaS53S0210000_29.l0;
        if (launchConfig2 != null) {
            strLJJIIZI = MemoriesPlayerMob.LJJIIZI(launchConfig2);
        } else {
            strLJJIIZI = null;
        }
        creativeMobEvent.appendParam(MiPushMessage.KEY_TITLE, strLJJIIZI);
        LaunchConfig launchConfig3 = (LaunchConfig) aLambdaS53S0210000_29.l0;
        if (launchConfig3 != null) {
            themeVideoInfo = launchConfig3.getThemeVideoInfo();
        }
        if (themeVideoInfo != null && !themeVideoInfo.isEmpty()) {
            i = 0;
        } else {
            i = 1;
        }
        creativeMobEvent.appendParam("has_memories_recall", 1 ^ i);
        creativeMobEvent.appendParam("story_category", "memories");
        creativeMobEvent.appendParam("flashback_status", aLambdaS53S0210000_29.z2 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS53S0210000_29 aLambdaS53S0210000_29, Object obj) {
        String enterMethod;
        String strLJJIIZI;
        int i;
        Mob mob;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_method", ((MemoriesPlayerMob.MultiSelectMethod) aLambdaS53S0210000_29.l0).getMethod());
        LaunchConfig launchConfig = (LaunchConfig) aLambdaS53S0210000_29.l1;
        List<MemoriesThemeVideoServerInfo> themeVideoInfo = null;
        if (launchConfig != null && (mob = launchConfig.getMob()) != null) {
            enterMethod = mob.getEnterMethod();
        } else {
            enterMethod = null;
        }
        creativeMobEvent.appendParam("flashback_enter_method", enterMethod);
        LaunchConfig launchConfig2 = (LaunchConfig) aLambdaS53S0210000_29.l1;
        if (launchConfig2 != null) {
            strLJJIIZI = MemoriesPlayerMob.LJJIIZI(launchConfig2);
        } else {
            strLJJIIZI = null;
        }
        creativeMobEvent.appendParam(MiPushMessage.KEY_TITLE, strLJJIIZI);
        LaunchConfig launchConfig3 = (LaunchConfig) aLambdaS53S0210000_29.l1;
        if (launchConfig3 != null) {
            themeVideoInfo = launchConfig3.getThemeVideoInfo();
        }
        if (themeVideoInfo != null && !themeVideoInfo.isEmpty()) {
            i = 0;
        } else {
            i = 1;
        }
        creativeMobEvent.appendParam("has_memories_recall", 1 ^ i);
        creativeMobEvent.appendParam("story_category", "memories");
        creativeMobEvent.appendParam("flashback_status", aLambdaS53S0210000_29.z2 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS53S0210000_29 aLambdaS53S0210000_29, Object obj) {
        int value;
        List<FilterConfig.FilterConfigItem> items;
        FilterConfig.FilterConfigItem filterConfigItem;
        C1369390ld8 setState = (C1369390ld8) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        UIEvent uIEvent = new UIEvent((C1369300lcz) aLambdaS53S0210000_29.l1);
        UIEvent uIEvent2 = new UIEvent(Boolean.valueOf(aLambdaS53S0210000_29.z2));
        C1369280lcx c1369280lcx = (C1369280lcx) aLambdaS53S0210000_29.l0;
        int i = c1369280lcx.LJFF;
        FilterConfig filterConfig = c1369280lcx.LIZLLL.LJIIL;
        if (filterConfig != null && (items = filterConfig.getItems()) != null && (filterConfigItem = (FilterConfig.FilterConfigItem) CollectionsKt___CollectionsKt.firstOrNull((List) items)) != null) {
            value = filterConfigItem.getValue();
        } else {
            value = 80;
        }
        return C1369390ld8.LIZ(setState, null, null, null, uIEvent, null, null, null, null, null, null, null, uIEvent2, null, null, new UIEvent(new C1369250lcu(i, value)), null, 96247);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS53S0210000_29(View view, MomentNotesCompatible momentNotesCompatible, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = view;
        this.l1 = momentNotesCompatible;
        this.z2 = z;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS53S0210000_29(com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob.MultiSelectMethod r3, com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig r4, boolean r5, int r6) {
        /*
            r2 = this;
            r2.$t = r6
            int r6 = 1 - r6
            if (r6 == 0) goto L12
            r1 = r2
            r1.l0 = r3
            r1.l1 = r4
            r1.z2 = r5
            r0 = 1
        Le:
            r1.<init>(r0)
            return
        L12:
            r1 = r2
            r1.l1 = r3
            r1.l0 = r4
            r1.z2 = r5
            r0 = 1
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS53S0210000_29.<init>(com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob$MultiSelectMethod, com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig, boolean, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS53S0210000_29(RecordBeautyBuriedManager recordBeautyBuriedManager, boolean z, BeautifySegmentInfo beautifySegmentInfo, int i) {
        super(1);
        this.$t = i;
        this.l1 = recordBeautyBuriedManager;
        this.z2 = z;
        this.l0 = beautifySegmentInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS53S0210000_29(C1369300lcz c1369300lcz, boolean z, C1369280lcx c1369280lcx, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1369300lcz;
        this.z2 = z;
        this.l0 = c1369280lcx;
    }
}
