package kotlin.jvm.internal;

import X.C01NW;
import X.C1271860j5p;
import X.C1306550jzm;
import X.C821360W3v;
import X.InterfaceC1319840kLD;
import X.InterfaceC1340760ksx;
import X.InterfaceC1341060ktR;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.router.RouterServiceKt;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.favorites.model.CollectsResponse;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.param.ShootParam;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.o.collect.core.CollectViewModel;
import com.ss.android.ugc.aweme.o.collect.util.CollectEventDispatcher;
import com.ss.android.ugc.aweme.panel.prop.PropDetailFeedPanel;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.external.legacy.IAVRouterIntentParser;
import com.ss.android.ugc.aweme.setting.performance.SearchVisionScanNewPageEnable;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStructExtKt;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.albumfeed.model.TeenAlbumModel;
import com.ss.android.ugc.aweme.teen.albumfeed.presenter.TeenAlbumPresenter;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes22.dex */
public class ALambdaS52S0210000_28 extends Lambda implements Function1 {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS52S0210000_28 aLambdaS52S0210000_28, Object obj) {
        final InterfaceC1340760ksx interfaceC1340760ksxLIZIZ;
        InterfaceC1341060ktR awemeCollectClient = (InterfaceC1341060ktR) obj;
        Intrinsics.checkNotNullParameter(awemeCollectClient, "$this$awemeCollectClient");
        final CollectViewModel collectViewModel = (CollectViewModel) aLambdaS52S0210000_28.l1;
        final InterfaceC1319840kLD interfaceC1319840kLD = (InterfaceC1319840kLD) aLambdaS52S0210000_28.l0;
        awemeCollectClient.LJFF(new Function3<EventMapBuilder, Boolean, Aweme, Unit>() { // from class: com.ss.android.ugc.aweme.o.collect.core.CollectViewModel$bind$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder, Boolean bool, Aweme aweme) throws JSONException {
                CollectAction collectAction;
                EventMapBuilder setAwemeDefaultMob = eventMapBuilder;
                boolean zBooleanValue = bool.booleanValue();
                Aweme aweme2 = aweme;
                Intrinsics.checkNotNullParameter(setAwemeDefaultMob, "$this$setAwemeDefaultMob");
                Intrinsics.checkNotNullParameter(aweme2, "aweme");
                CollectEventDispatcher collectEventDispatcher = collectViewModel.e;
                if (zBooleanValue) {
                    collectAction = CollectAction.COLLECT;
                } else {
                    collectAction = CollectAction.UNCOLLECT;
                }
                collectEventDispatcher.LJI(collectAction, aweme2, interfaceC1319840kLD, setAwemeDefaultMob);
                return Unit.INSTANCE;
            }
        });
        if (aLambdaS52S0210000_28.z2) {
            awemeCollectClient.LIZ(new ALambdaS912S0100000_28((CollectViewModel) aLambdaS52S0210000_28.l1, 299));
            interfaceC1340760ksxLIZIZ = awemeCollectClient.LIZIZ();
        } else {
            interfaceC1340760ksxLIZIZ = null;
        }
        final CollectViewModel collectViewModel2 = (CollectViewModel) aLambdaS52S0210000_28.l1;
        awemeCollectClient.LJI(new InterfaceC1340760ksx() { // from class: X.0kt1
            @Override // X.InterfaceC1340760ksx
            public final Set<InterfaceC1340810kt2<C1341050ktQ, InterfaceC1340780ksz, CollectsResponse>> LIZ() {
                Set<InterfaceC1340810kt2<C1341050ktQ, InterfaceC1340780ksz, CollectsResponse>> setMutableSetOf = SetsKt__SetsKt.mutableSetOf(collectViewModel2.g);
                InterfaceC1340760ksx<C1341050ktQ, InterfaceC1340780ksz, CollectsResponse> interfaceC1340760ksx = interfaceC1340760ksxLIZIZ;
                if (interfaceC1340760ksx != null) {
                    setMutableSetOf.addAll(interfaceC1340760ksx.LIZ());
                }
                return setMutableSetOf;
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS52S0210000_28 aLambdaS52S0210000_28, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        IAVRouterIntentParser iAVRouterIntentParserProvideRouterIntentParser = execute.legacyService().legacyRouterService().provideRouterIntentParser();
        if (aLambdaS52S0210000_28.z2) {
            iAVRouterIntentParserProvideRouterIntentParser.directFromPushIntent((Activity) aLambdaS52S0210000_28.l0, (Uri) aLambdaS52S0210000_28.l1, true);
        } else if (SearchVisionScanNewPageEnable.INSTANCE.getEnable() && Intrinsics.areEqual(RouterServiceKt.getQueryParameterSafely((Uri) aLambdaS52S0210000_28.l1, "enter_scan"), ProfileManager.VERSION)) {
            execute.legacyService().legacyRouterService().provideScanRouterIntentParser().parserTo((Context) aLambdaS52S0210000_28.l0, (Uri) aLambdaS52S0210000_28.l1, true);
        } else {
            iAVRouterIntentParserProvideRouterIntentParser.parserTo((Context) aLambdaS52S0210000_28.l0, (Uri) aLambdaS52S0210000_28.l1, true);
        }
        String name = execute.classnameService().getVideoRecordActivityClass().getName();
        C1271860j5p.LIZJ((Uri) aLambdaS52S0210000_28.l1, name);
        return name;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS52S0210000_28 aLambdaS52S0210000_28, Object obj) {
        InteractStickerStruct flashMobSticker;
        Boolean boolValueOf;
        String str;
        String shootWay;
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        Lazy lazyLIZLLL = FeedDescExternalKt.LIZLLL(new ALambdaS859S0100000_28((PropDetailFeedPanel) aLambdaS52S0210000_28.l1, 527));
        String str2 = "prop_as_templage_page";
        if (Intrinsics.areEqual(((PropDetailFeedPanel) aLambdaS52S0210000_28.l1).getEventType(), "prop_as_templage_page")) {
            ShootParam shootParam = ((PropDetailFeedPanel) aLambdaS52S0210000_28.l1).param.getShootParam();
            if (shootParam != null && (shootWay = shootParam.getShootWay()) != null) {
                str2 = shootWay;
            }
        } else {
            String str3 = (String) lazyLIZLLL.getValue();
            str2 = (str3 == null || StringsKt__StringsKt.isBlank(str3)) ? "prop_page" : (String) lazyLIZLLL.getValue();
        }
        Aweme aweme = (Aweme) aLambdaS52S0210000_28.l0;
        Music music = null;
        if (aweme != null && (flashMobSticker = InteractStickerStructExtKt.getFlashMobSticker(aweme)) != null) {
            Aweme aweme2 = (Aweme) aLambdaS52S0210000_28.l0;
            FlashMobInfoStruct flashMobInfoStruct = flashMobSticker.flashMobInfo;
            if (flashMobInfoStruct != null) {
                if (aweme2 != null) {
                    str = aweme2.flashMobSpeakId;
                } else {
                    str = null;
                }
                flashMobInfoStruct.setSpeakId(str);
            }
            FlashMobInfoStruct flashMobInfoStruct2 = flashMobSticker.flashMobInfo;
            if (flashMobInfoStruct2 != null) {
                if (aweme2 != null) {
                    boolValueOf = Boolean.valueOf(aweme2.isUseMusic);
                } else {
                    boolValueOf = null;
                }
                flashMobInfoStruct2.setIsUseMusic(boolValueOf);
            }
        } else {
            flashMobSticker = null;
        }
        Aweme aweme3 = (Aweme) aLambdaS52S0210000_28.l0;
        if (aweme3 != null) {
            music = aweme3.getMusic();
        }
        Creation creation = CreationDslKt.creation(new ALambdaS0S1410000_9(aLambdaS52S0210000_28.z2, str2, (PropDetailFeedPanel) aLambdaS52S0210000_28.l1, (Aweme) aLambdaS52S0210000_28.l0, flashMobSticker, music, 1));
        IComposerService iComposerServiceComposerService = execute.composerService();
        Activity activity = ((PropDetailFeedPanel) aLambdaS52S0210000_28.l1).getActivity();
        Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
        AlbumComposer album = creation.getAlbum();
        Intrinsics.checkNotNull(album);
        EditorComposer infiniEditor = creation.getInfiniEditor();
        Intrinsics.checkNotNull(infiniEditor);
        IComposerService.DefaultImpls.startAlbum$default(iComposerServiceComposerService, activity, album, infiniEditor, creation.getPublish(), creation.getBizData(), null, null, null, null, 288, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS52S0210000_28 aLambdaS52S0210000_28, Object obj) {
        int iIntValue;
        boolean z;
        int iIntValue2;
        boolean z2;
        String imprId;
        String imprId2;
        int iIntValue3;
        boolean z3;
        int iIntValue4;
        boolean z4;
        List<Aweme> items;
        TeenAlbumModel teenAlbumModel = (TeenAlbumModel) obj;
        if (aLambdaS52S0210000_28.z2 && teenAlbumModel != null && (items = teenAlbumModel.getItems()) != null && (!items.isEmpty())) {
            MutableLiveData<TeenAlbumInfo> mutableLiveData = ((TeenAlbumPresenter) aLambdaS52S0210000_28.l1).LIZ().u;
            List<Aweme> items2 = teenAlbumModel.getItems();
            Intrinsics.checkNotNull(items2);
            mutableLiveData.setValue(items2.get(0).teenAlbumInfo);
        }
        TeenAlbumPresenter teenAlbumPresenter = (TeenAlbumPresenter) aLambdaS52S0210000_28.l1;
        int i = ((C1306550jzm) aLambdaS52S0210000_28.l0).LIZJ;
        teenAlbumPresenter.getClass();
        if (teenAlbumModel != null && teenAlbumModel.status_code == 0) {
            teenAlbumPresenter.LIZ().x.setValue(Boolean.valueOf(teenAlbumModel.isCollected()));
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        Integer maxCursor = teenAlbumModel.getMaxCursor();
                        if (maxCursor != null) {
                            iIntValue4 = maxCursor.intValue();
                        } else {
                            iIntValue4 = 0;
                        }
                        teenAlbumPresenter.LIZLLL = iIntValue4;
                        MutableLiveData<Boolean> mutableLiveData2 = teenAlbumPresenter.LIZ().h;
                        Integer hasMore = teenAlbumModel.getHasMore();
                        if (hasMore != null && hasMore.intValue() == 0) {
                            z4 = false;
                        } else {
                            z4 = true;
                        }
                        mutableLiveData2.setValue(Boolean.valueOf(z4));
                    }
                } else {
                    Integer minCursor = teenAlbumModel.getMinCursor();
                    if (minCursor != null) {
                        iIntValue3 = minCursor.intValue();
                    } else {
                        iIntValue3 = 0;
                    }
                    teenAlbumPresenter.LIZJ = iIntValue3;
                    MutableLiveData<Boolean> mutableLiveData3 = teenAlbumPresenter.LIZ().g;
                    if (teenAlbumPresenter.LIZJ != 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    mutableLiveData3.setValue(Boolean.valueOf(z3));
                }
            } else {
                Integer minCursor2 = teenAlbumModel.getMinCursor();
                if (minCursor2 != null) {
                    iIntValue = minCursor2.intValue();
                } else {
                    iIntValue = 0;
                }
                teenAlbumPresenter.LIZJ = iIntValue;
                MutableLiveData<Boolean> mutableLiveData4 = teenAlbumPresenter.LIZ().g;
                if (teenAlbumPresenter.LIZJ != 0) {
                    z = true;
                } else {
                    z = false;
                }
                mutableLiveData4.setValue(Boolean.valueOf(z));
                Integer maxCursor2 = teenAlbumModel.getMaxCursor();
                if (maxCursor2 != null) {
                    iIntValue2 = maxCursor2.intValue();
                } else {
                    iIntValue2 = 0;
                }
                teenAlbumPresenter.LIZLLL = iIntValue2;
                MutableLiveData<Boolean> mutableLiveData5 = teenAlbumPresenter.LIZ().h;
                Integer hasMore2 = teenAlbumModel.getHasMore();
                if (hasMore2 != null && hasMore2.intValue() == 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                mutableLiveData5.setValue(Boolean.valueOf(z2));
            }
            List<Aweme> listLIZ = C01NW.LIZ(teenAlbumModel.getItems(), false);
            if (listLIZ.isEmpty()) {
                teenAlbumPresenter.LJI(i, -1, 0);
            } else {
                LogPbBean logPb = teenAlbumModel.getLogPb();
                if (logPb != null) {
                    imprId = logPb.getImprId();
                } else {
                    imprId = null;
                }
                if (StringUtilsKt.isNonNullOrEmpty(imprId)) {
                    for (Aweme aweme : listLIZ) {
                        LogPbBean logPb2 = teenAlbumModel.getLogPb();
                        if (logPb2 != null) {
                            imprId2 = logPb2.getImprId();
                        } else {
                            imprId2 = null;
                        }
                        aweme.setRequestId(imprId2);
                    }
                }
                C821360W3v.LIZ("album", listLIZ);
                ArrayList arrayList = new ArrayList();
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            List<Aweme> value = teenAlbumPresenter.LIZ().a.getValue();
                            if (value != null) {
                                arrayList.addAll(value);
                            }
                            arrayList.addAll(listLIZ);
                        }
                    } else {
                        arrayList.addAll(listLIZ);
                        List<Aweme> value2 = teenAlbumPresenter.LIZ().a.getValue();
                        if (value2 != null) {
                            arrayList.addAll(value2);
                        }
                    }
                } else {
                    arrayList.addAll(listLIZ);
                }
                teenAlbumPresenter.LIZ().a.setValue(arrayList);
                teenAlbumPresenter.LJI(i, 0, 0);
            }
        } else {
            teenAlbumPresenter.LJI(i, -2, 0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS52S0210000_28(PropDetailFeedPanel propDetailFeedPanel, Aweme aweme, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = propDetailFeedPanel;
        this.l0 = aweme;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS52S0210000_28(boolean z, TeenAlbumPresenter teenAlbumPresenter, C1306550jzm c1306550jzm, int i) {
        super(1);
        this.$t = i;
        this.z2 = z;
        this.l1 = teenAlbumPresenter;
        this.l0 = c1306550jzm;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS52S0210000_28(boolean z, CollectViewModel collectViewModel, InterfaceC1319840kLD interfaceC1319840kLD, int i) {
        super(1);
        this.$t = i;
        this.z2 = z;
        this.l1 = collectViewModel;
        this.l0 = interfaceC1319840kLD;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS52S0210000_28(boolean z, Activity activity, Uri uri, int i) {
        super(1);
        this.$t = i;
        this.z2 = z;
        this.l0 = activity;
        this.l1 = uri;
    }
}
