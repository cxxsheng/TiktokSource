package kotlin.jvm.internal;

import X.C0TTS;
import X.C1264904qS;
import X.C1265004qT;
import X.C13384055n;
import X.C747560TDz;
import X.C753920Tb1;
import X.C758170Ths;
import X.C769960U2d;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.download.SaveSettingsKevaService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.setting.CoverDiagnoseExperience;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.navi.NaviScene;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.navi.NaviScene$initEditFeature$1$onEndBtnClick$1$1;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPublishMobData;
import com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData;
import com.ss.android.ugc.aweme.shortvideo.newcover.InfiniCoverEditData;
import com.ss.android.ugc.aweme.shortvideo.newcover.NleCoverEditExportModel;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishFragment;
import com.ss.android.ugc.aweme.shortvideo.ui.SaveSettingsChoicePanel;
import com.ss.android.ugc.aweme.shortvideo.ui.UserAutonomyStatementDialog;
import com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemePublishFragment;
import com.ss.android.ugc.aweme.wavepublish.WavePublisherFactory$createImageGroupPublisher$1;
import com.ss.android.ugc.aweme.wavepublish.WavePublisherFactory$createNormalPublisher$1;
import com.ss.android.ugc.aweme.wavepublish.WavePublisherFactory$createTeenPublisher$1;
import com.ss.android.ugc.aweme.wavepublish.imagegroup.ImageGroupPreUploadTask;
import com.ss.bduploader.BDImageInfo;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import com.ss.ugc.aweme.creative.PublishDeclareItem;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes11.dex */
public class ALambdaS594S0200000_18 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS594S0200000_18(Creation creation, ImagesPublishFragment imagesPublishFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = creation;
        this.l1 = imagesPublishFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS594S0200000_18(Creation creation, EditAwemePublishFragment editAwemePublishFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = creation;
        this.l1 = editAwemePublishFragment;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS594S0200000_18(NaviScene naviScene, View view, int i) {
        super(2);
        this.$t = i;
        this.l1 = naviScene;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS594S0200000_18(UserAutonomyStatementDialog userAutonomyStatementDialog, C747560TDz c747560TDz, int i) {
        super(2);
        this.$t = i;
        this.l1 = userAutonomyStatementDialog;
        this.l0 = c747560TDz;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS594S0200000_18 aLambdaS594S0200000_18, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        if (((Boolean) obj2).booleanValue()) {
            ((PublishCallback) aLambdaS594S0200000_18.l0).onProgress(iIntValue, ((C0TTS) aLambdaS594S0200000_18.l1).LIZIZ);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS594S0200000_18(SaveSettingsChoicePanel saveSettingsChoicePanel, C1264904qS c1264904qS, int i) {
        super(2);
        this.$t = i;
        this.l1 = saveSettingsChoicePanel;
        this.l0 = c1264904qS;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS594S0200000_18 aLambdaS594S0200000_18, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        if (((Boolean) obj2).booleanValue()) {
            PublishCallback publishCallback = ((WavePublisherFactory$createImageGroupPublisher$1) aLambdaS594S0200000_18.l1).LIZIZ;
            if (publishCallback == null) {
                Intrinsics.throwUninitializedPropertyAccessException("callback");
                publishCallback = null;
            }
            publishCallback.onProgress(iIntValue, ((C0TTS) aLambdaS594S0200000_18.l0).LIZIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS594S0200000_18 aLambdaS594S0200000_18, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        if (((Boolean) obj2).booleanValue()) {
            PublishCallback publishCallback = ((WavePublisherFactory$createNormalPublisher$1) aLambdaS594S0200000_18.l1).LIZJ;
            if (publishCallback == null) {
                Intrinsics.throwUninitializedPropertyAccessException("callback");
                publishCallback = null;
            }
            publishCallback.onProgress(iIntValue, ((C0TTS) aLambdaS594S0200000_18.l0).LIZIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS594S0200000_18 aLambdaS594S0200000_18, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        if (((Boolean) obj2).booleanValue()) {
            PublishCallback publishCallback = ((WavePublisherFactory$createTeenPublisher$1) aLambdaS594S0200000_18.l1).LIZJ;
            if (publishCallback == null) {
                Intrinsics.throwUninitializedPropertyAccessException("callback");
                publishCallback = null;
            }
            publishCallback.onProgress(iIntValue, ((C0TTS) aLambdaS594S0200000_18.l0).LIZIZ);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS594S0200000_18(WavePublisherFactory$createTeenPublisher$1 wavePublisherFactory$createTeenPublisher$1, C0TTS c0tts, int i) {
        super(2);
        this.$t = i;
        this.l1 = wavePublisherFactory$createTeenPublisher$1;
        this.l0 = c0tts;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS594S0200000_18 aLambdaS594S0200000_18, Object obj, Object obj2) {
        AVChallenge aVChallenge = (AVChallenge) obj;
        List<AVChallenge> avChallenges = (List) obj2;
        Intrinsics.checkNotNullParameter(avChallenges, "avChallenges");
        if (aVChallenge != null) {
            C769960U2d c769960U2d = ((ImagesPublishFragment) aLambdaS594S0200000_18.l1).p;
            if (c769960U2d == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hashTagsModule");
                c769960U2d = null;
            }
            c769960U2d.LJ(aVChallenge);
        }
        ImagesPublishFragment imagesPublishFragment = (ImagesPublishFragment) aLambdaS594S0200000_18.l1;
        for (AVChallenge aVChallenge2 : avChallenges) {
            C769960U2d c769960U2d2 = imagesPublishFragment.p;
            if (c769960U2d2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hashTagsModule");
                c769960U2d2 = null;
            }
            c769960U2d2.LJ(aVChallenge2);
        }
        PublishComposer publish = ((Creation) aLambdaS594S0200000_18.l0).getPublish();
        Intrinsics.checkNotNull(publish);
        publish.setChallenge(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS594S0200000_18 aLambdaS594S0200000_18, Object obj, Object obj2) {
        String chooseText;
        String text = (String) obj;
        String icon = (String) obj2;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Function2<? super String, ? super String, Unit> function2 = ((UserAutonomyStatementDialog) aLambdaS594S0200000_18.l1).confirmAction;
        if (function2 != null) {
            function2.invoke(text, icon);
        }
        UserAutonomyStatementDialog userAutonomyStatementDialog = (UserAutonomyStatementDialog) aLambdaS594S0200000_18.l1;
        PublishDeclareItem publishDeclareItem = ((C747560TDz) aLambdaS594S0200000_18.l0).a.getPublishModel().getPublishDeclareItem();
        String str = "";
        if (publishDeclareItem == null || (chooseText = publishDeclareItem.getChooseText()) == null) {
            chooseText = "";
        }
        String str2 = ((UserAutonomyStatementDialog) aLambdaS594S0200000_18.l1).enterFrom;
        if (str2 != null) {
            str = str2;
        }
        userAutonomyStatementDialog.mobClickItem(chooseText, str);
        ((UserAutonomyStatementDialog) aLambdaS594S0200000_18.l1).dismissAllowingStateLoss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS594S0200000_18 aLambdaS594S0200000_18, Object obj, Object obj2) {
        AVChallenge aVChallenge = (AVChallenge) obj;
        List<AVChallenge> avChallenges = (List) obj2;
        Intrinsics.checkNotNullParameter(avChallenges, "avChallenges");
        if (aVChallenge != null) {
            C769960U2d c769960U2d = ((EditAwemePublishFragment) aLambdaS594S0200000_18.l1).r;
            if (c769960U2d == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hashTagsModule");
                c769960U2d = null;
            }
            c769960U2d.LJ(aVChallenge);
        }
        EditAwemePublishFragment editAwemePublishFragment = (EditAwemePublishFragment) aLambdaS594S0200000_18.l1;
        for (AVChallenge aVChallenge2 : avChallenges) {
            C769960U2d c769960U2d2 = editAwemePublishFragment.r;
            if (c769960U2d2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hashTagsModule");
                c769960U2d2 = null;
            }
            c769960U2d2.LJ(aVChallenge2);
        }
        PublishComposer publish = ((Creation) aLambdaS594S0200000_18.l0).getPublish();
        Intrinsics.checkNotNull(publish);
        publish.setChallenge(null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS594S0200000_18 aLambdaS594S0200000_18, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        BDImageInfo infoNotNull = (BDImageInfo) obj2;
        Intrinsics.checkNotNullParameter(infoNotNull, "infoNotNull");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("index:");
        sb.append(iIntValue);
        sb.append(" complete");
        C753920Tb1.LIZIZ(StringBuilderCache.release(sb));
        ((ImageGroupPreUploadTask) aLambdaS594S0200000_18.l1).b.put(((List) aLambdaS594S0200000_18.l0).get(iIntValue), infoNotNull);
        ((ImageGroupPreUploadTask) aLambdaS594S0200000_18.l1).c.put(((List) aLambdaS594S0200000_18.l0).get(iIntValue), 100);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS594S0200000_18(WavePublisherFactory$createImageGroupPublisher$1 wavePublisherFactory$createImageGroupPublisher$1, C0TTS c0tts, int i) {
        super(2);
        this.$t = i;
        this.l1 = wavePublisherFactory$createImageGroupPublisher$1;
        this.l0 = c0tts;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS594S0200000_18 aLambdaS594S0200000_18, Object obj, Object obj2) {
        CreationData creationData;
        boolean zIsEditAwemeAfterPublishFromBottomBar;
        InfiniPublishMobData publishMobData;
        InfiniCoverEditData infiniCoverEditData;
        NleCoverEditExportModel nleCoverEditExportModel = (NleCoverEditExportModel) obj;
        Integer num = (Integer) obj2;
        NaviScene naviScene = (NaviScene) aLambdaS594S0200000_18.l1;
        naviScene.z = nleCoverEditExportModel;
        naviScene.LLLILZLLLI();
        if (nleCoverEditExportModel != null) {
            ICoverEditData iCoverEditDataLLJLLL = ((NaviScene) aLambdaS594S0200000_18.l1).LLJLLL();
            if ((iCoverEditDataLLJLLL instanceof InfiniCoverEditData) && (infiniCoverEditData = (InfiniCoverEditData) iCoverEditDataLLJLLL) != null) {
                creationData = infiniCoverEditData.getCreationData();
            } else {
                creationData = null;
            }
            if (creationData != null && (publishMobData = creationData.getPublishMobData()) != null) {
                zIsEditAwemeAfterPublishFromBottomBar = publishMobData.isEditAwemeAfterPublishFromBottomBar();
            } else {
                zIsEditAwemeAfterPublishFromBottomBar = false;
            }
            if (CoverDiagnoseExperience.INSTANCE.enable() == 1 && zIsEditAwemeAfterPublishFromBottomBar) {
                NaviScene naviScene2 = (NaviScene) aLambdaS594S0200000_18.l1;
                BuildersKt__Builders_commonKt.launch$default(naviScene2.v, null, null, new NaviScene$initEditFeature$1$onEndBtnClick$1$1(naviScene2, nleCoverEditExportModel, num, (View) aLambdaS594S0200000_18.l0, null), 3, null);
            } else {
                ((NaviScene) aLambdaS594S0200000_18.l1).LLLIIIIL(nleCoverEditExportModel);
                ((NaviScene) aLambdaS594S0200000_18.l1).LLJLIL(false, null);
                ((NaviScene) aLambdaS594S0200000_18.l1).LLLIZZ(nleCoverEditExportModel, num);
                ((NaviScene) aLambdaS594S0200000_18.l1).LLJJL();
            }
        } else {
            ((NaviScene) aLambdaS594S0200000_18.l1).LLLIZZ(nleCoverEditExportModel, num);
            ((NaviScene) aLambdaS594S0200000_18.l1).LLJJL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS594S0200000_18 aLambdaS594S0200000_18, Object obj, Object obj2) {
        C1265004qT data = (C1265004qT) obj;
        View itemView = (View) obj2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        if (!C13384055n.LIZIZ(itemView, 500L)) {
            String str = data.LIZIZ;
            if (Intrinsics.areEqual(str, ((SaveSettingsChoicePanel) aLambdaS594S0200000_18.l1).getString(R.string.__res_0x7f115439))) {
                ((SaveSettingsChoicePanel) aLambdaS594S0200000_18.l1).mobChooseDownloadPath("local");
                Lazy<SaveSettingsKevaService> lazy = SaveSettingsKevaService.LIZIZ;
                C758170Ths.LIZ().LJ(1);
                C758170Ths.LIZ().LIZLLL();
                C1264904qS c1264904qS = (C1264904qS) aLambdaS594S0200000_18.l0;
                List<C1265004qT> list = ((SaveSettingsChoicePanel) aLambdaS594S0200000_18.l1).queryListData();
                c1264904qS.getClass();
                Intrinsics.checkNotNullParameter(list, "list");
                c1264904qS.a = list;
                c1264904qS.notifyDataSetChanged();
            } else if (Intrinsics.areEqual(str, ((SaveSettingsChoicePanel) aLambdaS594S0200000_18.l1).getString(R.string.__res_0x7f1125eb))) {
                SaveSettingsChoicePanel saveSettingsChoicePanel = (SaveSettingsChoicePanel) aLambdaS594S0200000_18.l1;
                saveSettingsChoicePanel.checkCloudAlbumPermission(new ALambdaS543S0200000_18(saveSettingsChoicePanel, (C1264904qS) aLambdaS594S0200000_18.l0, 11));
            } else if (Intrinsics.areEqual(str, ((SaveSettingsChoicePanel) aLambdaS594S0200000_18.l1).getString(R.string.__res_0x7f11542d))) {
                SaveSettingsChoicePanel saveSettingsChoicePanel2 = (SaveSettingsChoicePanel) aLambdaS594S0200000_18.l1;
                saveSettingsChoicePanel2.checkCloudAlbumPermission(new ALambdaS543S0200000_18(saveSettingsChoicePanel2, (C1264904qS) aLambdaS594S0200000_18.l0, 12));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS594S0200000_18(WavePublisherFactory$createNormalPublisher$1 wavePublisherFactory$createNormalPublisher$1, C0TTS c0tts, int i) {
        super(2);
        this.$t = i;
        this.l1 = wavePublisherFactory$createNormalPublisher$1;
        this.l0 = c0tts;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS594S0200000_18(ImageGroupPreUploadTask imageGroupPreUploadTask, ImageGroupPreUploadTask imageGroupPreUploadTask2, List<String> list) {
        super(2);
        this.$t = list;
        this.l1 = imageGroupPreUploadTask;
        this.l0 = imageGroupPreUploadTask2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS594S0200000_18(PublishCallback publishCallback, C0TTS c0tts, int i) {
        super(2);
        this.$t = i;
        this.l0 = publishCallback;
        this.l1 = c0tts;
    }
}
