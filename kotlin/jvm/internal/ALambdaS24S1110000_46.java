package kotlin.jvm.internal;

import X.AbstractC2184831AVy;
import X.C1139710feg;
import X.C18ED;
import X.C1AW8;
import X.C1AW9;
import X.C1AWC;
import X.C2184801AVv;
import X.C2184811AVw;
import X.C2184821AVx;
import X.C2187151Ac2;
import X.C2187251AcC;
import X.C779860Ubl;
import X.InterfaceC2186531Ab2;
import X.InterfaceC2187131Ac0;
import com.bytedance.ies.logic.model.ProfileNaviTab;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.PageConfig;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorState;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes42.dex */
public class ALambdaS24S1110000_46 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS24S1110000_46 aLambdaS24S1110000_46, Object obj) {
        PageConfig.Builder pageConfig = (PageConfig.Builder) obj;
        Intrinsics.checkNotNullParameter(pageConfig, "$this$pageConfig");
        ALambdaS111S0110000_46 aLambdaS111S0110000_46 = new ALambdaS111S0110000_46(aLambdaS24S1110000_46.z2, (DetailPagePanelParams) aLambdaS24S1110000_46.l1, 10);
        pageConfig.getClass();
        pageConfig.LIZIZ = aLambdaS111S0110000_46;
        pageConfig.LIZJ = new ALambdaS170S1100000_46(aLambdaS24S1110000_46.s0, (DetailPagePanelParams) aLambdaS24S1110000_46.l1, 10);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS24S1110000_46 aLambdaS24S1110000_46, Object obj) {
        Throwable th = (Throwable) obj;
        NextLiveData<AbstractC2184831AVy> nextLiveData = ((C1AW9) aLambdaS24S1110000_46.l1).a;
        Intrinsics.checkNotNull(th);
        nextLiveData.setValue(new C2184821AVx(th, aLambdaS24S1110000_46.z2));
        if (!aLambdaS24S1110000_46.z2) {
            ((C1AW9) aLambdaS24S1110000_46.l1).b.setValue(0L);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getGoldLikeList error, aid=");
        sb.append(aLambdaS24S1110000_46.s0);
        sb.append(", error=");
        sb.append(th.getMessage());
        C779860Ubl.LIZIZ("GoldLikeViewModel", StringBuilderCache.release(sb));
        C1AWC.LIZ(-1, ((C1AW9) aLambdaS24S1110000_46.l1).c, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS24S1110000_46 aLambdaS24S1110000_46, Object obj) {
        String strLIZ;
        String strLIZJ;
        C1139710feg c1139710feg = (C1139710feg) obj;
        long jValueOf = 0L;
        if (c1139710feg.LIZIZ() == 0 && c1139710feg.LIZ() != null) {
            C1AW9 c1aw9 = (C1AW9) aLambdaS24S1110000_46.l1;
            c1aw9.i++;
            C1AW8 c1aw8 = (C1AW8) c1139710feg.LIZ();
            if (c1aw8 == null || (strLIZ = c1aw8.LIZ()) == null) {
                strLIZ = "0";
            }
            c1aw9.k = strLIZ;
            C1AW9 c1aw92 = (C1AW9) aLambdaS24S1110000_46.l1;
            C1AW8 c1aw82 = (C1AW8) c1139710feg.LIZ();
            if (c1aw82 == null || (strLIZJ = c1aw82.LIZJ()) == null) {
                strLIZJ = "";
            }
            c1aw92.j = strLIZJ;
            ((C1AW9) aLambdaS24S1110000_46.l1).a.setValue(new C2184811AVw(new C2184801AVv(c1139710feg.LIZ(), aLambdaS24S1110000_46.z2)));
            if (!aLambdaS24S1110000_46.z2) {
                NextLiveData<Long> nextLiveData = ((C1AW9) aLambdaS24S1110000_46.l1).b;
                C1AW8 c1aw83 = (C1AW8) c1139710feg.LIZ();
                if (c1aw83 != null) {
                    jValueOf = Long.valueOf(c1aw83.LIZLLL());
                }
                nextLiveData.setValue(jValueOf);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getGoldLikeList success, aid=");
            sb.append(aLambdaS24S1110000_46.s0);
            C779860Ubl.LIZJ("GoldLikeViewModel", StringBuilderCache.release(sb));
            C1AWC.LIZ(0, ((C1AW9) aLambdaS24S1110000_46.l1).c, true);
        } else {
            ((C1AW9) aLambdaS24S1110000_46.l1).a.setValue(new C2184821AVx(new Throwable(c1139710feg.LIZJ()), aLambdaS24S1110000_46.z2));
            if (!aLambdaS24S1110000_46.z2) {
                ((C1AW9) aLambdaS24S1110000_46.l1).b.setValue(0L);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getGoldLikeList fail, aid=");
            sb2.append(aLambdaS24S1110000_46.s0);
            sb2.append(", errorNum=");
            sb2.append(c1139710feg.LIZIZ());
            C779860Ubl.LIZIZ("GoldLikeViewModel", StringBuilderCache.release(sb2));
            C1AWC.LIZ(c1139710feg.LIZIZ(), ((C1AW9) aLambdaS24S1110000_46.l1).c, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS24S1110000_46 aLambdaS24S1110000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        C2187251AcC c2187251AcCLJFF = C2187151Ac2.LJFF(((Integer) aLambdaS24S1110000_46.l1).intValue(), aLambdaS24S1110000_46.s0, aLambdaS24S1110000_46.z2);
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        String str = setStateImmediate.headStickerPath;
        String str2 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str3 = setStateImmediate.avatarPictureKey;
        String str4 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcCLJFF, str, str2, list4, str3, str4, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S1110000_46(String str, boolean z, Integer num, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.z2 = z;
        this.l1 = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S1110000_46(C1AW9 c1aw9, boolean z, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1aw9;
        this.z2 = z;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S1110000_46(boolean z, DetailPagePanelParams detailPagePanelParams, String str, int i) {
        super(1);
        this.$t = i;
        this.z2 = z;
        this.l1 = detailPagePanelParams;
        this.s0 = str;
    }
}
