package kotlin.jvm.internal;

import X.C05D0;
import X.C0KK8;
import X.C1631860sST;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1750190vXK;
import X.C1754050vdY;
import X.C534140KqP;
import X.C543230LCc;
import X.InterfaceC534120KqN;
import X.InterfaceC538910Ky6;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.campaign_impl.cross_diversion.capcut.CrossDiversionDeeplinkRouter;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.abtest.ImCancelTopSortOptExp;
import com.ss.android.ugc.aweme.im.business.recovermsgpage.ChatRecoverMsgActivity;
import com.ss.android.ugc.aweme.im.sdk.module.session.event.SessionPageEventUtils;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.WorkBenchSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.sdk.utils.bizCell.stickTop.BizStickTopCommonAbility;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.message2.onlinelist.fold.SkylightFolderRepository;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService;
import com.ss.android.ugc.aweme.openplatform.share.share.SharePipeline;
import com.ss.android.ugc.aweme.services.clonex.NaviPublishMediaInfo;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.edit.InfiniComposerDSL;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfigDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.PageEditorDSL;
import com.ss.android.ugc.aweme.services.composer.flow.result.InfiniIMShareModel;
import com.ss.android.ugc.aweme.services.composer.publish.AnchorDsl;
import com.ss.android.ugc.aweme.services.composer.publish.PublishComposerDsl;
import com.ss.android.ugc.aweme.services.social.composer.slabs.CommerceAnchor;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Mob;
import com.ss.android.ugc.aweme.story.shootvideo.edit.IMEditUtils;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.effect.EditorAIGCEffect;
import com.ss.ugc.aweme.sharetostory.ShareImageToStoryModel;
import com.ss.ugc.aweme.sharetostory.ShareVideoToStoryModel;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Flowable;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes5.dex */
public class ALambdaS82S0110000_12 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS82S0110000_12(C534140KqP c534140KqP, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = c534140KqP;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS82S0110000_12(InterfaceC538910Ky6 interfaceC538910Ky6, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC538910Ky6;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS82S0110000_12(Message message, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = message;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS82S0110000_12(CrossDiversionDeeplinkRouter crossDiversionDeeplinkRouter, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = crossDiversionDeeplinkRouter;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS82S0110000_12(Challenge challenge, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = challenge;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS82S0110000_12(ChatRecoverMsgActivity chatRecoverMsgActivity, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = chatRecoverMsgActivity;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS82S0110000_12(WorkBenchSessionInteract workBenchSessionInteract, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = workBenchSessionInteract;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS82S0110000_12(Music music, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = music;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS82S0110000_12(SharePipeline sharePipeline, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = sharePipeline;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS82S0110000_12(Anchor anchor, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = anchor;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS82S0110000_12(ShareVideoToStoryModel shareVideoToStoryModel, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = shareVideoToStoryModel;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS82S0110000_12(List list, List<Message> list2, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l0 = list;
        this.z1 = list2;
    }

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS82S0110000_12 aLambdaS82S0110000_12, Object obj) {
        InterfaceC534120KqN it = (InterfaceC534120KqN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onLoadNewer((List) aLambdaS82S0110000_12.l0, aLambdaS82S0110000_12.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS82S0110000_12 aLambdaS82S0110000_12, Object obj) {
        InterfaceC534120KqN it = (InterfaceC534120KqN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onLoadOlder((List) aLambdaS82S0110000_12.l0, aLambdaS82S0110000_12.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS82S0110000_12 aLambdaS82S0110000_12, Object obj) {
        Throwable th = (Throwable) obj;
        InterfaceC538910Ky6 interfaceC538910Ky6 = (InterfaceC538910Ky6) aLambdaS82S0110000_12.l0;
        if (interfaceC538910Ky6 != null) {
            boolean z = aLambdaS82S0110000_12.z1;
            Intrinsics.checkNotNull(th);
            interfaceC538910Ky6.LIZ(th, z);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS82S0110000_12 aLambdaS82S0110000_12, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.album(new ALambdaS105S0110000_38(aLambdaS82S0110000_12.z1, (boolean) aLambdaS82S0110000_12.l0, (Pair<Integer, Integer>) 24));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS82S0110000_12 aLambdaS82S0110000_12, Object obj) {
        InterfaceC534120KqN it = (InterfaceC534120KqN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onSendMessageAsyncResp((Message) aLambdaS82S0110000_12.l0, aLambdaS82S0110000_12.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS82S0110000_12 aLambdaS82S0110000_12, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.album(new ALambdaS105S0110000_38(aLambdaS82S0110000_12.z1, (boolean) aLambdaS82S0110000_12.l0, (Pair<Integer, Integer>) 26));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS82S0110000_12 aLambdaS82S0110000_12, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.album(new ALambdaS105S0110000_38(aLambdaS82S0110000_12.z1, (boolean) aLambdaS82S0110000_12.l0, (Pair<Integer, Integer>) 28));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS82S0110000_12 aLambdaS82S0110000_12, Object obj) {
        PageEditorDSL editor = (PageEditorDSL) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        IMEditUtils.LIZ(editor, aLambdaS82S0110000_12.z1, (InfiniIMShareModel) aLambdaS82S0110000_12.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS82S0110000_12 aLambdaS82S0110000_12, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.editor(new ALambdaS82S0110000_12((InfiniIMShareModel) aLambdaS82S0110000_12.l0, aLambdaS82S0110000_12.z1, 26));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS82S0110000_12 aLambdaS82S0110000_12, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C05D0 c05d0 = ((ChatRecoverMsgActivity) aLambdaS82S0110000_12.l0).i;
        if (c05d0 != null) {
            c05d0.notifyDataSetChanged();
        }
        ((ChatRecoverMsgActivity) aLambdaS82S0110000_12.l0).Y3().setValue(Boolean.valueOf(aLambdaS82S0110000_12.z1));
        ((ChatRecoverMsgActivity) aLambdaS82S0110000_12.l0).Z3().setValue(Boolean.valueOf(aLambdaS82S0110000_12.z1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS82S0110000_12 aLambdaS82S0110000_12, Object obj) {
        IMModuleTag iMModuleTag = IMModuleTag.TOP_ONLINE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("wyh xxxx notifyFoldSkylight fold is ");
        sb.append(aLambdaS82S0110000_12.z1);
        HashMap<String, String> map = null;
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        IMKevaConfig.Companion.getClass();
        IMKevaConfig iMKevaConfigLIZ = C1750190vXK.LIZ();
        HashMap<String, String> map2 = ((SkylightFolderRepository) aLambdaS82S0110000_12.l0).LIZIZ;
        if (map2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("map");
        } else {
            map = map2;
        }
        iMKevaConfigLIZ.setSkylightFolderMap(map);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS82S0110000_12 aLambdaS82S0110000_12, Object obj) {
        ShareDataWrapService wrap = (ShareDataWrapService) obj;
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        ((SharePipeline) aLambdaS82S0110000_12.l0).LJ.LJI(wrap.LIZIZ);
        if (aLambdaS82S0110000_12.z1) {
            return ((SharePipeline) aLambdaS82S0110000_12.l0).LJFF(wrap);
        }
        C1631860sST c1631860sSTLJIL = Flowable.LJIL(wrap.LIZIZ);
        Intrinsics.checkNotNull(c1631860sSTLJIL);
        return c1631860sSTLJIL;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS82S0110000_12 aLambdaS82S0110000_12, Object obj) {
        String mid;
        com.ss.android.ugc.aweme.services.social.composer.slabs.Music music = (com.ss.android.ugc.aweme.services.social.composer.slabs.Music) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        Music music2 = (Music) aLambdaS82S0110000_12.l0;
        if (music2 != null) {
            mid = music2.getMid();
        } else {
            mid = null;
        }
        music.setId(mid);
        music.setAuto(false);
        music.setImageBeat(aLambdaS82S0110000_12.z1);
        music.setLoop(true);
        music.setMusic((Music) aLambdaS82S0110000_12.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS82S0110000_12 aLambdaS82S0110000_12, Object obj) {
        String mid;
        com.ss.android.ugc.aweme.services.social.composer.slabs.Music music = (com.ss.android.ugc.aweme.services.social.composer.slabs.Music) obj;
        Intrinsics.checkNotNullParameter(music, "$this$music");
        Music music2 = (Music) aLambdaS82S0110000_12.l0;
        if (music2 != null) {
            mid = music2.getMid();
        } else {
            mid = null;
        }
        music.setId(mid);
        music.setAuto(false);
        music.setImageBeat(aLambdaS82S0110000_12.z1);
        music.setLoop(true);
        music.setMusic((Music) aLambdaS82S0110000_12.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS82S0110000_12 aLambdaS82S0110000_12, Object obj) {
        String stickerId;
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        if (aLambdaS82S0110000_12.z1) {
            InfiniIMShareModel infiniIMShareModel = (InfiniIMShareModel) aLambdaS82S0110000_12.l0;
            if (infiniIMShareModel == null || (stickerId = infiniIMShareModel.getStickerId()) == null) {
                stickerId = "";
            }
            infiniEditor.setAigcEffect(new EditorAIGCEffect(stickerId));
            infiniEditor.music(AFLambdaS365S0000000_12.get$arr$(828));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS82S0110000_12 aLambdaS82S0110000_12, Object obj) {
        PageEditorDSL editor = (PageEditorDSL) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        IMEditUtils.LIZ(editor, false, (InfiniIMShareModel) aLambdaS82S0110000_12.l0);
        if (aLambdaS82S0110000_12.z1) {
            editor.basic(AFLambdaS396S0000000_38.get$arr$(756));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS82S0110000_12 aLambdaS82S0110000_12, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        List list = (List) aLambdaS82S0110000_12.l0;
        boolean z = aLambdaS82S0110000_12.z1;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            infiniEditor.instance(new ALambdaS6S1010000_12((String) it.next(), z, 2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS82S0110000_12 aLambdaS82S0110000_12, Object obj) {
        PublishComposerDsl publish = (PublishComposerDsl) obj;
        Intrinsics.checkNotNullParameter(publish, "$this$publish");
        String cid = ((Challenge) aLambdaS82S0110000_12.l0).getCid();
        if (cid != null && !StringsKt__StringsKt.isBlank(cid) && !aLambdaS82S0110000_12.z1) {
            publish.challenge(new ALambdaS63S1000000_12(cid, 13));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS82S0110000_12 aLambdaS82S0110000_12, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        infiniEditor.music(AFLambdaS365S0000000_12.get$arr$(214));
        infiniEditor.instance(new ALambdaS896S0100000_12((C0KK8) aLambdaS82S0110000_12.l0, 185));
        infiniEditor.setSupportLivePhoto(aLambdaS82S0110000_12.z1);
        infiniEditor.setLivePhotoInitVolume(Float.valueOf(0.0f));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS82S0110000_12 aLambdaS82S0110000_12, Object obj) {
        String str;
        CommerceAnchor commerceAnchor = (CommerceAnchor) obj;
        Intrinsics.checkNotNullParameter(commerceAnchor, "$this$commerceAnchor");
        commerceAnchor.setTag("晒单");
        commerceAnchor.setIcon(((C534140KqP) aLambdaS82S0110000_12.l0).LIZLLL);
        commerceAnchor.setId(((C534140KqP) aLambdaS82S0110000_12.l0).LIZJ);
        commerceAnchor.setType(20002);
        commerceAnchor.setCommerce(true);
        commerceAnchor.setTitle(((C534140KqP) aLambdaS82S0110000_12.l0).LJFF);
        if (aLambdaS82S0110000_12.z1) {
            str = ((C534140KqP) aLambdaS82S0110000_12.l0).LJIIL;
        } else {
            str = ((C534140KqP) aLambdaS82S0110000_12.l0).LJ;
        }
        commerceAnchor.setContent(str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS82S0110000_12 aLambdaS82S0110000_12, Object obj) {
        Integer numValueOf;
        BaseResponse baseResponse = (BaseResponse) obj;
        CrashlyticsWrapper.log(String.valueOf(baseResponse));
        IMModuleTag iMModuleTag = IMModuleTag.CSBBox;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pin box: ");
        if (baseResponse != null) {
            numValueOf = Integer.valueOf(baseResponse.error_code);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (baseResponse != null && baseResponse.error_code == 0) {
            boolean z = BizStickTopCommonAbility.a;
            BizStickTopCommonAbility.LJ("pigeon_csb", aLambdaS82S0110000_12.z1);
            Function0 function0 = (Function0) aLambdaS82S0110000_12.l0;
            if (function0 != null) {
                function0.invoke();
            }
        } else {
            C1745020vOz.LJIIIIZZ(C1740710vI2.LJ(), "修改失败", 0, 12);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS82S0110000_12 aLambdaS82S0110000_12, Object obj) {
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse != null && baseResponse.status_code == 0) {
            if (ImCancelTopSortOptExp.LIZ()) {
                IMModuleTag iMModuleTag = IMModuleTag.UNPINNED_SORTED;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("work bench pin click ");
                sb.append(((WorkBenchSessionInteract) aLambdaS82S0110000_12.l0).a);
                sb.append(' ');
                sb.append(((WorkBenchSessionInteract) aLambdaS82S0110000_12.l0).i);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                if (aLambdaS82S0110000_12.z1) {
                    C1754050vdY.LJ().LJJZZIII(System.currentTimeMillis(), ((WorkBenchSessionInteract) aLambdaS82S0110000_12.l0).a);
                }
            }
            SessionPageEventUtils.LJIILJJIL("workbench_top_click", AFLambdaS309S0000000_12.get$arr$(252), null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS82S0110000_12 aLambdaS82S0110000_12, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setStory(Boolean.valueOf(aLambdaS82S0110000_12.z1));
        bizData.setAwemeType(109);
        bizData.setCategoryDa(20);
        bizData.activity(new ALambdaS896S0100000_12((NaviPublishMediaInfo) aLambdaS82S0110000_12.l0, 493));
        String str = "aweme_avatar";
        bizData.setShootWay("aweme_avatar");
        if (((NaviPublishMediaInfo) aLambdaS82S0110000_12.l0).getType() == 1) {
            str = "aweme_avatar_duet";
        }
        bizData.setContentType(str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS82S0110000_12 aLambdaS82S0110000_12, Object obj) {
        AnchorDsl anchor = (AnchorDsl) obj;
        Intrinsics.checkNotNullParameter(anchor, "$this$anchor");
        anchor.setTitle(((Anchor) aLambdaS82S0110000_12.l0).getTitle());
        anchor.setType(((Anchor) aLambdaS82S0110000_12.l0).getType());
        anchor.setContent(((Anchor) aLambdaS82S0110000_12.l0).getContent());
        anchor.setSource(Integer.valueOf(((Anchor) aLambdaS82S0110000_12.l0).getSource()));
        anchor.setTag(((Anchor) aLambdaS82S0110000_12.l0).getTag());
        anchor.setId(((Anchor) aLambdaS82S0110000_12.l0).getId());
        if (((Anchor) aLambdaS82S0110000_12.l0).getIcon() != null) {
            anchor.setIcon(GsonUtil.toJson(((Anchor) aLambdaS82S0110000_12.l0).getIcon()));
        }
        anchor.setCommerceAnchor(aLambdaS82S0110000_12.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS82S0110000_12 aLambdaS82S0110000_12, Object obj) {
        String str;
        String str2;
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        HashMap<String, String> map = ((CrossDiversionDeeplinkRouter) aLambdaS82S0110000_12.l0).logExtraMap;
        if (map == null || (str = map.get("shoot_way")) == null) {
            str = "lv_sync";
        }
        bizData.setShootWay(str);
        HashMap<String, String> map2 = ((CrossDiversionDeeplinkRouter) aLambdaS82S0110000_12.l0).logExtraMap;
        if (map2 == null || (str2 = map2.get("enter_from")) == null) {
            str2 = "jy_export_page";
        }
        bizData.setEnterFrom(str2);
        if (aLambdaS82S0110000_12.z1) {
            bizData.activity(new ALambdaS896S0100000_12((CrossDiversionDeeplinkRouter) aLambdaS82S0110000_12.l0, 148));
            HashMap<String, String> map3 = ((CrossDiversionDeeplinkRouter) aLambdaS82S0110000_12.l0).logExtraMap;
            if (map3 != null) {
                bizData.setCoreTrackParams(map3);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS82S0110000_12 aLambdaS82S0110000_12, Object obj) {
        String str;
        C543230LCc c543230LCc;
        String str2;
        List listSplit$default;
        List mutableList;
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setInfiniEditor(CreationDslKt.infiniEditor(new ALambdaS896S0100000_12((CrossDiversionDeeplinkRouter) aLambdaS82S0110000_12.l0, 145)));
        C543230LCc c543230LCc2 = ((CrossDiversionDeeplinkRouter) aLambdaS82S0110000_12.l0).crossDiversionParams;
        if (c543230LCc2 != null) {
            str = c543230LCc2.LIZIZ;
        } else {
            str = null;
        }
        if (StringExtKt.isNotNullOrEmpty(str) && (c543230LCc = ((CrossDiversionDeeplinkRouter) aLambdaS82S0110000_12.l0).crossDiversionParams) != null && (str2 = c543230LCc.LIZIZ) != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listSplit$default)) != null) {
            creation.setPublish(CreationDslKt.publish(new ALambdaS896S0100000_12(mutableList, (List<String>) MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO)));
        }
        creation.setBizData(CreationDslKt.bizData(new ALambdaS82S0110000_12((CrossDiversionDeeplinkRouter) aLambdaS82S0110000_12.l0, aLambdaS82S0110000_12.z1, 4)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS82S0110000_12 aLambdaS82S0110000_12, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setInfiniEditor(CreationDslKt.infiniEditor(new ALambdaS82S0110000_12(aLambdaS82S0110000_12.z1, (C0KK8) aLambdaS82S0110000_12.l0, 7)));
        creation.setBizData(CreationDslKt.bizData(AFLambdaS365S0000000_12.get$arr$(215)));
        creation.setFeatureConfig(CreationDslKt.featureConfig(AFLambdaS365S0000000_12.get$arr$(217)));
        creation.setFlowConfig(CreationDslKt.flowConfig(AFLambdaS365S0000000_12.get$arr$(220)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS82S0110000_12 aLambdaS82S0110000_12, Object obj) {
        String str;
        AnchorDsl anchor = (AnchorDsl) obj;
        Intrinsics.checkNotNullParameter(anchor, "$this$anchor");
        anchor.setTag("晒单");
        anchor.setIcon(((C534140KqP) aLambdaS82S0110000_12.l0).LIZLLL);
        anchor.setId(((C534140KqP) aLambdaS82S0110000_12.l0).LIZJ);
        anchor.setType(20002);
        anchor.setCommerceAnchor(true);
        anchor.setTitle(((C534140KqP) aLambdaS82S0110000_12.l0).LJFF);
        if (aLambdaS82S0110000_12.z1) {
            str = ((C534140KqP) aLambdaS82S0110000_12.l0).LJIIL;
        } else {
            str = ((C534140KqP) aLambdaS82S0110000_12.l0).LJ;
        }
        anchor.setContent(str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS82S0110000_12 aLambdaS82S0110000_12, Object obj) {
        String shootWay;
        String shootWay2;
        Map<String, String> passThrough;
        Mob mob = (Mob) obj;
        Intrinsics.checkNotNullParameter(mob, "$this$mob");
        if (Intrinsics.areEqual(((ShareVideoToStoryModel) aLambdaS82S0110000_12.l0).getEnterFrom(), "flashback")) {
            mob.setContentSource("upload");
            mob.setContentType("share");
            mob.setShootWay("self_share");
            mob.setEnterFrom("flashback");
        } else {
            mob.setContentSource("upload");
            mob.setContentType("share");
            String str = null;
            if (aLambdaS82S0110000_12.z1) {
                shootWay2 = "share_button_long_press";
            } else {
                BizData bizdata = ((ShareVideoToStoryModel) aLambdaS82S0110000_12.l0).getBizdata();
                if (bizdata != null) {
                    shootWay = bizdata.getShootWay();
                } else {
                    shootWay = null;
                }
                if (!TextUtils.isEmpty(shootWay)) {
                    BizData bizdata2 = ((ShareVideoToStoryModel) aLambdaS82S0110000_12.l0).getBizdata();
                    if (bizdata2 != null) {
                        shootWay2 = bizdata2.getShootWay();
                    } else {
                        shootWay2 = null;
                    }
                    Intrinsics.checkNotNull(shootWay2);
                } else {
                    shootWay2 = "others_share";
                }
            }
            mob.setShootWay(shootWay2);
            String enterFrom = ((ShareVideoToStoryModel) aLambdaS82S0110000_12.l0).getEnterFrom();
            String str2 = "";
            if (enterFrom == null) {
                enterFrom = "";
            }
            mob.setEnterFrom(enterFrom);
            String shootEnterFrom = ((ShareVideoToStoryModel) aLambdaS82S0110000_12.l0).getShootEnterFrom();
            if (shootEnterFrom != null) {
                str2 = shootEnterFrom;
            }
            mob.setShootEnterFrom(str2);
            Map<String, String> extraInfo = ((ShareVideoToStoryModel) aLambdaS82S0110000_12.l0).getExtraInfo();
            if (extraInfo != null) {
                str = extraInfo.get("authorUid");
            }
            mob.setOwnVideo(Intrinsics.areEqual(str, AccountProxyService.userService().getCurUserId()));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ShareVideoToStoryModel shareVideoToStoryModel = (ShareVideoToStoryModel) aLambdaS82S0110000_12.l0;
            if (!TextUtils.isEmpty(shareVideoToStoryModel.getUnmodifiablePublishParams())) {
                String unmodifiablePublishParams = shareVideoToStoryModel.getUnmodifiablePublishParams();
                Intrinsics.checkNotNull(unmodifiablePublishParams);
                linkedHashMap.put("vs_extra", unmodifiablePublishParams);
            }
            BizData bizdata3 = shareVideoToStoryModel.getBizdata();
            if (bizdata3 != null && (passThrough = bizdata3.getPassThrough()) != null) {
                String str3 = passThrough.get("is_share_from_share");
                String str4 = "0";
                if (str3 == null) {
                    str3 = "0";
                }
                linkedHashMap.put("is_share_from_share", str3);
                String str5 = passThrough.get("is_from_slide");
                if (str5 != null) {
                    str4 = str5;
                }
                linkedHashMap.put("is_from_slide", str4);
            }
            mob.setPassThrough(linkedHashMap);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS82S0110000_12 aLambdaS82S0110000_12, Object obj) {
        String shootWay;
        String shootWay2;
        Map<String, String> passThrough;
        Mob mob = (Mob) obj;
        Intrinsics.checkNotNullParameter(mob, "$this$mob");
        mob.setContentType("share");
        if (aLambdaS82S0110000_12.z1) {
            shootWay = "share_button_long_press";
        } else if (Intrinsics.areEqual(((ShareImageToStoryModel) aLambdaS82S0110000_12.l0).getEnterFrom(), "flashback")) {
            shootWay = "self_share";
        } else if (Intrinsics.areEqual(((ShareImageToStoryModel) aLambdaS82S0110000_12.l0).getEnterFrom(), "live")) {
            shootWay = "live_share";
        } else {
            BizData bizdata = ((ShareImageToStoryModel) aLambdaS82S0110000_12.l0).getBizdata();
            shootWay = null;
            if (bizdata != null) {
                shootWay2 = bizdata.getShootWay();
            } else {
                shootWay2 = null;
            }
            if (!TextUtils.isEmpty(shootWay2)) {
                BizData bizdata2 = ((ShareImageToStoryModel) aLambdaS82S0110000_12.l0).getBizdata();
                if (bizdata2 != null) {
                    shootWay = bizdata2.getShootWay();
                }
                Intrinsics.checkNotNull(shootWay);
            } else {
                shootWay = "others_share";
            }
        }
        mob.setShootWay(shootWay);
        String contentSource = ((ShareImageToStoryModel) aLambdaS82S0110000_12.l0).getContentSource();
        if (contentSource == null) {
            contentSource = "upload";
        }
        mob.setContentSource(contentSource);
        mob.setEnterFrom(((ShareImageToStoryModel) aLambdaS82S0110000_12.l0).getEnterFrom());
        String enterMethod = ((ShareImageToStoryModel) aLambdaS82S0110000_12.l0).getEnterMethod();
        String str = "";
        if (enterMethod == null) {
            enterMethod = "";
        }
        mob.setEnterMethod(enterMethod);
        String shootEnterFrom = ((ShareImageToStoryModel) aLambdaS82S0110000_12.l0).getShootEnterFrom();
        if (shootEnterFrom != null) {
            str = shootEnterFrom;
        }
        mob.setShootEnterFrom(str);
        mob.setOwnVideo(Intrinsics.areEqual(((ShareImageToStoryModel) aLambdaS82S0110000_12.l0).getExtraInfo().get("authorUid"), AccountProxyService.userService().getCurUserId()));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ShareImageToStoryModel shareImageToStoryModel = (ShareImageToStoryModel) aLambdaS82S0110000_12.l0;
        if (!TextUtils.isEmpty(shareImageToStoryModel.getUnmodifiablePublishParams())) {
            String unmodifiablePublishParams = shareImageToStoryModel.getUnmodifiablePublishParams();
            Intrinsics.checkNotNull(unmodifiablePublishParams);
            linkedHashMap.put("vs_extra", unmodifiablePublishParams);
        }
        BizData bizdata3 = shareImageToStoryModel.getBizdata();
        if (bizdata3 != null && (passThrough = bizdata3.getPassThrough()) != null) {
            String str2 = passThrough.get("is_share_from_share");
            String str3 = "0";
            if (str2 == null) {
                str2 = "0";
            }
            linkedHashMap.put("is_share_from_share", str2);
            String str4 = passThrough.get("is_from_slide");
            if (str4 != null) {
                str3 = str4;
            }
            linkedHashMap.put("is_from_slide", str3);
        }
        mob.setPassThrough(linkedHashMap);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS82S0110000_12(boolean z, NaviPublishMediaInfo naviPublishMediaInfo, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = naviPublishMediaInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS82S0110000_12(boolean z, boolean z2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.z1 = z;
        this.l0 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS82S0110000_12(boolean z, boolean z2, Pair<Integer, Integer> pair) {
        super(1);
        this.$t = pair;
        this.z1 = z;
        this.l0 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS82S0110000_12(boolean z, InfiniIMShareModel infiniIMShareModel, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = infiniIMShareModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS82S0110000_12(boolean z, C0KK8 c0kk8, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = c0kk8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS82S0110000_12(boolean z, SkylightFolderRepository skylightFolderRepository, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = skylightFolderRepository;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS82S0110000_12(boolean z, ShareImageToStoryModel shareImageToStoryModel, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = shareImageToStoryModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS82S0110000_12(InfiniIMShareModel infiniIMShareModel, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = infiniIMShareModel;
        this.z1 = z;
    }
}
