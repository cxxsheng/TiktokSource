package kotlin.jvm.internal;

import X.C2268221DjV;
import Y.ACallableS1S2100000_8;
import Y.AOSubscribeS12S2000000_12;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.keyboard.utils.ImagesOpenAlbumUtils;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.services.composer.common.PublishHotSpotDsl;
import com.ss.android.ugc.aweme.services.composer.common.TextDsl;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerDsl;
import com.ss.android.ugc.aweme.services.composer.edit.EditorInstanceDSL;
import com.ss.android.ugc.aweme.services.composer.edit.EditorResourceDSL;
import com.ss.android.ugc.aweme.services.composer.edit.InfiniComposerDSL;
import com.ss.android.ugc.aweme.services.composer.flow.FlowAlbumDSL;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfigDSL;
import com.ss.android.ugc.aweme.services.composer.flow.FlowControlDSL;
import com.ss.android.ugc.aweme.services.composer.publish.AnchorDsl;
import com.ss.android.ugc.aweme.services.composer.publish.PublishComposerDsl;
import com.ss.android.ugc.aweme.services.social.composer.ComposerFrom;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Mob;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import io.reactivex.Observable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class ALambdaS22S2000000_12 extends Lambda implements Function1 {
    public final int $t;
    public String s0;
    public String s1;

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
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS22S2000000_12 aLambdaS22S2000000_12, Object obj) {
        PublishHotSpotDsl hotspot = (PublishHotSpotDsl) obj;
        Intrinsics.checkNotNullParameter(hotspot, "$this$hotspot");
        String str = aLambdaS22S2000000_12.s0;
        if (str == null) {
            str = "";
        }
        hotspot.setKeyword(str);
        hotspot.setHotspotId(aLambdaS22S2000000_12.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS22S2000000_12 aLambdaS22S2000000_12, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setShootWay(aLambdaS22S2000000_12.s1);
        bizData.setEnterFrom(aLambdaS22S2000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS22S2000000_12 aLambdaS22S2000000_12, Object obj) {
        PublishHotSpotDsl hotspot = (PublishHotSpotDsl) obj;
        Intrinsics.checkNotNullParameter(hotspot, "$this$hotspot");
        String str = aLambdaS22S2000000_12.s1;
        if (str == null) {
            str = "";
        }
        hotspot.setKeyword(str);
        hotspot.setHotspotId(aLambdaS22S2000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS22S2000000_12 aLambdaS22S2000000_12, Object obj) {
        JSONObject it = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Task.call(new ACallableS1S2100000_8(it, aLambdaS22S2000000_12.s0, aLambdaS22S2000000_12.s1, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS22S2000000_12 aLambdaS22S2000000_12, Object obj) {
        Integer it = (Integer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String uri = aLambdaS22S2000000_12.s1;
        String str = aLambdaS22S2000000_12.s0;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Observable observableCreate = Observable.create(new AOSubscribeS12S2000000_12(uri, str, 1));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS22S2000000_12 aLambdaS22S2000000_12, Object obj) {
        AnchorDsl anchor = (AnchorDsl) obj;
        Intrinsics.checkNotNullParameter(anchor, "$this$anchor");
        anchor.setType(4);
        anchor.setTitle(aLambdaS22S2000000_12.s0);
        anchor.setContent(aLambdaS22S2000000_12.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS22S2000000_12 aLambdaS22S2000000_12, Object obj) {
        AnchorDsl anchor = (AnchorDsl) obj;
        Intrinsics.checkNotNullParameter(anchor, "$this$anchor");
        anchor.setType(AnchorBusinessType.MICRO_GAME.getTYPE());
        anchor.setTitle(aLambdaS22S2000000_12.s0);
        anchor.setContent(aLambdaS22S2000000_12.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS22S2000000_12 aLambdaS22S2000000_12, Object obj) {
        FlowControlDSL next = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(next, "$this$next");
        next.setEnable(Boolean.TRUE);
        next.setUiTag(aLambdaS22S2000000_12.s1);
        next.setActionTag(aLambdaS22S2000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS22S2000000_12 aLambdaS22S2000000_12, Object obj) {
        Mob mob = (Mob) obj;
        Intrinsics.checkNotNullParameter(mob, "$this$mob");
        mob.setEnterFrom(aLambdaS22S2000000_12.s0);
        mob.setShootWay(aLambdaS22S2000000_12.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS22S2000000_12 aLambdaS22S2000000_12, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", aLambdaS22S2000000_12.s1);
        creativeMobEvent.appendParam("acc_url", aLambdaS22S2000000_12.s0);
        creativeMobEvent.appendParam("acc_path", "studio/composer");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS22S2000000_12 aLambdaS22S2000000_12, Object obj) {
        FlowControlDSL next = (FlowControlDSL) obj;
        Intrinsics.checkNotNullParameter(next, "$this$next");
        next.setEnable(Boolean.TRUE);
        next.setUiTag(aLambdaS22S2000000_12.s1);
        next.setActionTag(aLambdaS22S2000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS22S2000000_12 aLambdaS22S2000000_12, Object obj) {
        EditorResourceDSL resource = (EditorResourceDSL) obj;
        Intrinsics.checkNotNullParameter(resource, "$this$resource");
        resource.setUrl(aLambdaS22S2000000_12.s1);
        resource.setLocal(Boolean.TRUE);
        resource.setAudioPath(aLambdaS22S2000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS22S2000000_12 aLambdaS22S2000000_12, Object obj) {
        EditorInstanceDSL instance = (EditorInstanceDSL) obj;
        Intrinsics.checkNotNullParameter(instance, "$this$instance");
        instance.resource(new ALambdaS22S2000000_12(aLambdaS22S2000000_12.s1, aLambdaS22S2000000_12.s0, 28));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS22S2000000_12 aLambdaS22S2000000_12, Object obj) {
        PublishHotSpotDsl hotspot = (PublishHotSpotDsl) obj;
        Intrinsics.checkNotNullParameter(hotspot, "$this$hotspot");
        hotspot.setKeyword(aLambdaS22S2000000_12.s0);
        hotspot.setHotspotId(aLambdaS22S2000000_12.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS22S2000000_12 aLambdaS22S2000000_12, Object obj) {
        TextDsl text = (TextDsl) obj;
        Intrinsics.checkNotNullParameter(text, "$this$text");
        text.setBody(aLambdaS22S2000000_12.s0);
        text.setTitle(aLambdaS22S2000000_12.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS22S2000000_12 aLambdaS22S2000000_12, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setShootWay(aLambdaS22S2000000_12.s1);
        bizData.setEnterFrom(aLambdaS22S2000000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS22S2000000_12 aLambdaS22S2000000_12, Object obj) {
        TextDsl text = (TextDsl) obj;
        Intrinsics.checkNotNullParameter(text, "$this$text");
        text.setBody(aLambdaS22S2000000_12.s0);
        text.setTitle(aLambdaS22S2000000_12.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS22S2000000_12 aLambdaS22S2000000_12, Object obj) {
        EditComposerDsl editor = (EditComposerDsl) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        editor.setFrom(ComposerFrom.COMMENT_PUBLISH_COMPOSER_HELPER);
        editor.basic(new ALambdaS63S1000000_12(aLambdaS22S2000000_12.s0, 18));
        editor.uiConfig(AFLambdaS413S0000000_53.get$arr$(258));
        editor.images(new ALambdaS63S1000000_12(aLambdaS22S2000000_12.s1, 20));
        editor.music(AFLambdaS365S0000000_12.get$arr$(202));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS22S2000000_12 aLambdaS22S2000000_12, Object obj) {
        PublishComposerDsl publish = (PublishComposerDsl) obj;
        Intrinsics.checkNotNullParameter(publish, "$this$publish");
        publish.text(new ALambdaS22S2000000_12(aLambdaS22S2000000_12.s0, aLambdaS22S2000000_12.s1, 9));
        publish.landingStrategy(AFLambdaS365S0000000_12.get$arr$(297));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS22S2000000_12 aLambdaS22S2000000_12, Object obj) {
        EditComposerDsl editor = (EditComposerDsl) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        editor.setFrom(ComposerFrom.BASE_LIB_DEPEND);
        editor.basic(new ALambdaS63S1000000_12(aLambdaS22S2000000_12.s0, 106));
        editor.images(new ALambdaS63S1000000_12(aLambdaS22S2000000_12.s1, 108));
        editor.uiConfig(AFLambdaS413S0000000_53.get$arr$(304));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS22S2000000_12 aLambdaS22S2000000_12, Object obj) {
        FlowConfigDSL flowConfig = (FlowConfigDSL) obj;
        Intrinsics.checkNotNullParameter(flowConfig, "$this$flowConfig");
        flowConfig.setPublishNoLandingStack(PublishNoLandingStack.Companion.getPublishNoLandingStack(null));
        flowConfig.album(new ALambdaS63S1000000_12(aLambdaS22S2000000_12.s0, 116));
        flowConfig.editor(new ALambdaS63S1000000_12(aLambdaS22S2000000_12.s1, 118));
        flowConfig.camera(AFLambdaS365S0000000_12.get$arr$(600));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS22S2000000_12 aLambdaS22S2000000_12, Object obj) {
        EditComposerDsl editor = (EditComposerDsl) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        editor.basic(AFLambdaS365S0000000_12.get$arr$(607));
        editor.richText(new ALambdaS63S1000000_12(aLambdaS22S2000000_12.s1, 119));
        String str = aLambdaS22S2000000_12.s0;
        if (str != null) {
            editor.uiConfig(new ALambdaS101S1000000_53(str, 3));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS22S2000000_12 aLambdaS22S2000000_12, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        infiniEditor.instance(new ALambdaS63S1000000_12(aLambdaS22S2000000_12.s1, 125));
        infiniEditor.music(AFLambdaS365S0000000_12.get$arr$(665));
        infiniEditor.effect(new ALambdaS63S1000000_12(aLambdaS22S2000000_12.s0, 126));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS22S2000000_12 aLambdaS22S2000000_12, Object obj) {
        String strRelease;
        Mob mob = (Mob) obj;
        Intrinsics.checkNotNullParameter(mob, "$this$mob");
        mob.setEnterFrom(aLambdaS22S2000000_12.s0);
        if (TextUtils.isEmpty(aLambdaS22S2000000_12.s1)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("live_announce_submit_");
            sb.append(aLambdaS22S2000000_12.s0);
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = aLambdaS22S2000000_12.s1;
        }
        mob.setShootWay(strRelease);
        mob.setEnterMethod(aLambdaS22S2000000_12.s0);
        mob.setShootEnterFrom("live_page");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS22S2000000_12 aLambdaS22S2000000_12, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("EVENT_ORIGIN_FEATURE", "TEMAI");
        String str = aLambdaS22S2000000_12.s1;
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("prop_id", str);
        String str2 = aLambdaS22S2000000_12.s0;
        if (str2 == null) {
            str2 = "";
        }
        creativeMobEvent.appendParam("creation_id", str2);
        creativeMobEvent.appendParam("group_id", "");
        creativeMobEvent.appendParam("anchor_id", C2268221DjV.LIZ().getAccountService().getCurrentUserID());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS22S2000000_12 aLambdaS22S2000000_12, Object obj) {
        FlowAlbumDSL album = (FlowAlbumDSL) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.init(AFLambdaS365S0000000_12.get$arr$(210));
        album.next(new ALambdaS22S2000000_12(aLambdaS22S2000000_12.s1, aLambdaS22S2000000_12.s0, 2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS22S2000000_12 aLambdaS22S2000000_12, Object obj) {
        FlowConfigDSL flowConfig = (FlowConfigDSL) obj;
        Intrinsics.checkNotNullParameter(flowConfig, "$this$flowConfig");
        PublishNoLandingStack publishNoLandingStack = PublishNoLandingStack.Companion.getPublishNoLandingStack(null);
        ImagesOpenAlbumUtils.LIZIZ = publishNoLandingStack;
        flowConfig.setPublishNoLandingStack(publishNoLandingStack);
        flowConfig.album(new ALambdaS22S2000000_12(aLambdaS22S2000000_12.s1, aLambdaS22S2000000_12.s0, 3));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS22S2000000_12 aLambdaS22S2000000_12, Object obj) {
        PublishComposerDsl publish = (PublishComposerDsl) obj;
        Intrinsics.checkNotNullParameter(publish, "$this$publish");
        publish.text(new ALambdaS22S2000000_12(aLambdaS22S2000000_12.s0, aLambdaS22S2000000_12.s1, 6));
        publish.landingStrategy(AFLambdaS365S0000000_12.get$arr$(293));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS22S2000000_12 aLambdaS22S2000000_12, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("EVENT_ORIGIN_FEATURE", "TEMAI");
        String str = aLambdaS22S2000000_12.s1;
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("prop_id", str);
        String str2 = aLambdaS22S2000000_12.s0;
        if (str2 == null) {
            str2 = "";
        }
        creativeMobEvent.appendParam("creation_id", str2);
        creativeMobEvent.appendParam("group_id", "");
        creativeMobEvent.appendParam("anchor_id", C2268221DjV.LIZ().getAccountService().getCurrentUserID());
        creativeMobEvent.appendParam("page_type", "buyin_select");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS22S2000000_12 aLambdaS22S2000000_12, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("EVENT_ORIGIN_FEATURE", "TEMAI");
        String str = aLambdaS22S2000000_12.s1;
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("prop_id", str);
        String str2 = aLambdaS22S2000000_12.s0;
        if (str2 == null) {
            str2 = "";
        }
        creativeMobEvent.appendParam("creation_id", str2);
        creativeMobEvent.appendParam("group_id", "");
        creativeMobEvent.appendParam("anchor_id", C2268221DjV.LIZ().getAccountService().getCurrentUserID());
        creativeMobEvent.appendParam("page_type", "buyin_select");
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS22S2000000_12(java.lang.String r3, java.lang.String r4, int r5) {
        /*
            r2 = this;
            r2.$t = r5
            switch(r5) {
                case 0: goto Lf;
                case 1: goto Lf;
                case 2: goto L5;
                case 3: goto L5;
                case 4: goto L5;
                case 5: goto Lf;
                case 6: goto Lf;
                case 7: goto Lf;
                case 8: goto L5;
                case 9: goto Lf;
                case 10: goto Lf;
                case 11: goto L5;
                case 12: goto L5;
                case 13: goto Lf;
                case 14: goto L5;
                case 15: goto Lf;
                case 16: goto Lf;
                case 17: goto Lf;
                case 18: goto Lf;
                case 19: goto Lf;
                case 20: goto L5;
                case 21: goto Lf;
                case 22: goto Lf;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.s1 = r3
            r1.s0 = r4
            r0 = 1
        Lb:
            r1.<init>(r0)
            return
        Lf:
            r1 = r2
            r1.s0 = r3
            r1.s1 = r4
            r0 = 1
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS22S2000000_12.<init>(java.lang.String, java.lang.String, int):void");
    }
}
