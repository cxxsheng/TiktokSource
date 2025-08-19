package com.ss.android.ugc.aweme.emoji.emoticonpanel.page.small;

import X.AbstractC1739910vGk;
import X.AbstractC1740950vIQ;
import X.C0HQ8;
import X.C1739000vFH;
import X.C1739040vFL;
import X.C1739530vG8;
import X.C1739970vGq;
import X.C1740410vHY;
import X.C1740520vHj;
import X.C1740530vHk;
import X.C1740710vI2;
import X.C1742410vKm;
import X.C1883600z0V;
import Y.ACallableS14S1000000_34;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiExtParams;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelVM;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.pop.SmallEmojiPopHelper;
import com.ss.android.ugc.aweme.emoji.experiment.ABImAnimationSmallEmojiExp;
import com.ss.android.ugc.aweme.emoji.experiment.ImAnimateEmojiDiskOpt;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.smallemoji.RecentSmallEmojiRepo;
import com.ss.android.ugc.aweme.emoji.smallemoji.utils.EmojiResHelper;
import com.ss.android.ugc.aweme.emoji.utils.EmojiColumnsHelper;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.emoji.utils.LoadParams;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;

/* loaded from: classes29.dex */
public final class SmallPageVM extends AbstractC1739910vGk {
    public final EmojiResHelper LJIIL;
    public boolean LJIILIIL;
    public int LJIILJJIL;
    public final Lazy LJIILL;
    public final Lazy LJIILLIIL;
    public final HashSet<BaseEmoji> LJIIZILJ;
    public final ArrayList<BaseEmoji> LJIJ;
    public final SmallEmojiPopHelper LJIJI;

    @Override // com.ss.android.ugc.aweme.emoji.base.IEmojiType
    public final int LIZIZ() {
        return 1;
    }

    @Override // X.AbstractC1739910vGk
    public final void LJIIIZ() {
        super.LJIIIZ();
        if (IMInternalProxy.get().getExperimentService().LLD()) {
            EmojiServiceProxy.get().getSmallService().LIZLLL();
        }
    }

    public final int LJIILLIIL() {
        if (this.LJIILJJIL == 0) {
            IMLog.i("SmallPageModel", "recentEmojiRowCount == 0");
            List<BaseEmoji> listLoadBaseEmojiAndEnsureSize = this.LJIIL.loadBaseEmojiAndEnsureSize((List) RecentSmallEmojiRepo.LIZ().getValue(), 0);
            int i = 1;
            if (!listLoadBaseEmojiAndEnsureSize.isEmpty()) {
                if (listLoadBaseEmojiAndEnsureSize.size() > this.LIZLLL) {
                    i = 2;
                }
                this.LJIILJJIL = i;
            }
        }
        return this.LJIILJJIL;
    }

    @Override // X.AbstractC1739910vGk
    public final void LJI(BaseEmoji emojiItem) {
        Intrinsics.checkNotNullParameter(emojiItem, "emojiItem");
        emojiItem.LJIIIIZZ = "click_system_emoji_panel";
    }

    @Override // X.AbstractC1739910vGk
    public final void LJIILL(String str) {
        if (this.LIZJ.showLastEmoji) {
            RecentSmallEmojiRepo.LIZ().getValue();
        }
    }

    public final void LJIIZILJ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (!this.LIZJ.isChatRoomPanel || TextUtils.isEmpty(name)) {
            return;
        }
        CopyOnWriteArraySet<String> copyOnWriteArraySet = C1742410vKm.LIZLLL;
        if (!copyOnWriteArraySet.contains(name)) {
            copyOnWriteArraySet.add(name);
            EmojiResHelper.Companion.getClass();
            String strLIZ = EmojiResHelper.Companion.LIZ().LIZ(name);
            if (strLIZ != null && strLIZ.length() != 0) {
                Task.callInBackground(new ACallableS14S1000000_34(strLIZ, 5));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmallPageVM(EmoticonPanelVM panelModel, AbstractC1740950vIQ abstractC1740950vIQ) {
        super(panelModel, abstractC1740950vIQ);
        Intrinsics.checkNotNullParameter(panelModel, "panelModel");
        EmojiResHelper.Companion companion = EmojiResHelper.Companion;
        C1740710vI2.LIZJ();
        companion.getClass();
        this.LJIIL = EmojiResHelper.Companion.LIZ();
        C1740710vI2.LIZJ();
        this.LJIILL = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(297));
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(panelModel, 24));
        this.LJIIZILJ = new HashSet<>();
        this.LJIJ = new ArrayList<>();
        this.LJIJI = new SmallEmojiPopHelper(panelModel.LIZ);
    }

    @Override // X.AbstractC1739910vGk
    public final void LJIILJJIL(String str, C1740410vHY c1740410vHY) {
        C1739970vGq c1739970vGq;
        int i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryLoadData() called with: source = ");
        sb.append(str);
        IMLog.LIZIZ("SmallPageModel", StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        if (this.LIZJ.showLastEmoji) {
            List<String> list = (List) RecentSmallEmojiRepo.LIZ().getValue();
            if (list != null && !list.isEmpty()) {
                this.LJIJ.clear();
                this.LJIILIIL = false;
                List<BaseEmoji> listLoadBaseEmojiAndEnsureSize = this.LJIIL.loadBaseEmojiAndEnsureSize(list, 0);
                if (!listLoadBaseEmojiAndEnsureSize.isEmpty()) {
                    int i2 = this.LIZLLL;
                    if (((Boolean) this.LJIILL.getValue()).booleanValue()) {
                        if (listLoadBaseEmojiAndEnsureSize.size() <= i2) {
                            i = 1;
                        } else {
                            i = 2;
                        }
                        this.LJIILJJIL = i;
                        i2 *= i;
                    }
                    for (int i3 = 0; i3 < i2; i3++) {
                        if (i3 >= listLoadBaseEmojiAndEnsureSize.size()) {
                            BaseEmoji baseEmoji = new BaseEmoji();
                            baseEmoji.LJIIJ = 2;
                            this.LJIJ.add(baseEmoji);
                        } else {
                            BaseEmoji baseEmoji2 = listLoadBaseEmojiAndEnsureSize.get(i3);
                            if (!TextUtils.isEmpty(baseEmoji2.getText())) {
                                this.LJIILIIL = true;
                            }
                            if (i3 == 0) {
                                BaseEmoji baseEmoji3 = new BaseEmoji();
                                baseEmoji3.LJIIJ = 1;
                                this.LJIJ.add(baseEmoji3);
                            }
                            baseEmoji2.LJIIJ = 2;
                            this.LJIJ.add(baseEmoji2);
                        }
                    }
                    if (this.LJIILIIL) {
                        BaseEmoji baseEmoji4 = new BaseEmoji();
                        baseEmoji4.LJIIJ = 3;
                        this.LJIJ.add(baseEmoji4);
                    } else {
                        this.LJIJ.clear();
                    }
                }
            } else {
                this.LJIJ.clear();
                this.LJIILIIL = false;
            }
        }
        if (this.LIZJ.isCommentScene() && !((Boolean) this.LJIILL.getValue()).booleanValue()) {
            this.LJIIZILJ.clear();
            this.LJIJ.clear();
            this.LJIILIIL = false;
            EmojiColumnsHelper emojiColumnsHelper = EmojiColumnsHelper.LIZ;
            int iLJI = EmojiColumnsHelper.LJI(0, this.LIZ.LJIJJ, this.LIZJ.isLandscape);
            if (!CollectionUtils.isEmpty(null)) {
                if (iLJI <= 0) {
                    if (!this.LJIILIIL) {
                        this.LJIIZILJ.clear();
                        this.LJIJ.clear();
                    }
                } else {
                    Intrinsics.checkNotNull(null);
                    throw null;
                }
            }
        }
        if (this.LJIILIIL) {
            arrayList.addAll(this.LJIJ);
        }
        EmojiResHelper emojiResHelper = this.LJIIL;
        arrayList.addAll(emojiResHelper.loadBaseEmoji(0, emojiResHelper.getAllEmojiCount()));
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getAllEmojis cost:");
        sb2.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
        IMLog.LIZIZ("SmallPageModel", StringBuilderCache.release(sb2));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            LJI((BaseEmoji) it.next());
        }
        MutableStateFlow<C1739970vGq> mutableStateFlow = this.LJFF;
        if (arrayList.isEmpty()) {
            c1739970vGq = new C1739970vGq(C1740520vHj.LIZ, arrayList);
        } else {
            c1739970vGq = new C1739970vGq(C1740530vHk.LIZ, arrayList);
        }
        mutableStateFlow.setValue(c1739970vGq);
    }

    @Override // X.AbstractC1739910vGk
    public final boolean LJIIJ(View v, int i, BaseEmoji emoji) {
        boolean z;
        String strSubstring;
        boolean z2;
        int iDip2Px;
        int i2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        EmojiChooseParams emojiChooseParams = this.LIZJ;
        C1739040vFL c1739040vFL = new C1739040vFL();
        if (emojiChooseParams.getCallerType() == 0) {
            z = true;
        } else {
            z = false;
        }
        C1739000vFH c1739000vFH = c1739040vFL.LIZ;
        c1739000vFH.LIZIZ = z;
        c1739000vFH.LIZ = "emoji_preview";
        EmojiExtParams emojiExtParams = emojiChooseParams.extParams;
        if (emojiExtParams != null) {
            c1739040vFL.LIZ.LJFF = emojiExtParams.getAwemeId();
            c1739040vFL.LIZ.LJI = emojiExtParams.getCommentId();
            c1739040vFL.LIZ.LJIIIIZZ = emojiExtParams.getConvId();
            String chatType = emojiExtParams.getChatType();
            C1739000vFH c1739000vFH2 = c1739040vFL.LIZ;
            c1739000vFH2.LJIIJ = chatType;
            c1739000vFH2.LJIILIIL = 0L;
            c1739000vFH2.LJIILL = "pop_click";
            if (emojiExtParams.getToUserId() != null) {
                Long toUserId = emojiExtParams.getToUserId();
                Intrinsics.checkNotNull(toUserId);
                c1739040vFL.LIZ.LJIIJJI = toUserId.longValue();
            }
        }
        C1739530vG8 c1739530vG8 = new C1739530vG8(v, emoji, c1739040vFL.LIZ, 1);
        EmojiChooseParams emojiChooseParams2 = this.LIZJ;
        c1739530vG8.LJI = emojiChooseParams2;
        c1739530vG8.LJIIJ = emojiChooseParams2.lightDarkMode;
        c1739530vG8.LJFF = this.LIZLLL;
        c1739530vG8.LJ = i;
        if (emoji.LJIIJ == 2 && emoji.LJ == null) {
            SmallEmojiPopHelper smallEmojiPopHelper = this.LJIJI;
            if (smallEmojiPopHelper.LJ().isShowing()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(smallEmojiPopHelper.LJ());
            }
            return true;
        }
        SmallEmojiPopHelper smallEmojiPopHelper2 = this.LJIJI;
        smallEmojiPopHelper2.getClass();
        boolean z3 = c1739530vG8.LJIIJ;
        if (z3 && TiktokSkinHelper.isNightMode()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(smallEmojiPopHelper2.LIZLLL(), R.id.hmc);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f08287c);
            }
            smallEmojiPopHelper2.LIZIZ().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(smallEmojiPopHelper2.LIZ, R.color.__res_0x7f060198));
            smallEmojiPopHelper2.LIZ().setBackgroundResource(R.drawable.__res_0x7f081c10);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(smallEmojiPopHelper2.LJ());
        ViewGroup.LayoutParams layoutParams = smallEmojiPopHelper2.LIZJ().getLayoutParams();
        Boolean boolValueOf = null;
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams2.bottomMargin = 0;
        }
        if (z3 && TiktokSkinHelper.isNightMode()) {
            smallEmojiPopHelper2.LIZ().setBackgroundResource(R.drawable.__res_0x7f081c10);
        } else {
            smallEmojiPopHelper2.LIZ().setBackgroundResource(R.drawable.__res_0x7f081c0f);
        }
        BaseEmoji baseEmoji = c1739530vG8.LIZIZ;
        smallEmojiPopHelper2.LIZJ().setVisibility(0);
        String text = baseEmoji.getText();
        EmojiChooseParams emojiChooseParams3 = c1739530vG8.LJI;
        if (emojiChooseParams3 != null && emojiChooseParams3.isChatRoomPanel && ABImAnimationSmallEmojiExp.LIZ()) {
            if (ImAnimateEmojiDiskOpt.LIZ()) {
                EmojiResHelper.Companion.getClass();
                String strLIZ = EmojiResHelper.Companion.LIZ().LIZ(text);
                if (strLIZ != null) {
                    Drawable realDrawable = EmojiServiceProxy.get().getSmartAdapter().getRealDrawable(smallEmojiPopHelper2.LIZ, text);
                    LoadParams.Builder builder = new LoadParams.Builder(smallEmojiPopHelper2.LIZJ());
                    LoadParams loadParams = builder.LIZIZ;
                    loadParams.LIZJ = strLIZ;
                    loadParams.LJIIJ = "small_animate_emoji";
                    builder.LIZJ(Bitmap.Config.ARGB_8888);
                    LoadParams loadParams2 = builder.LIZIZ;
                    loadParams2.LJIJI = realDrawable;
                    loadParams2.LJI = true;
                    builder.LIZIZ(true);
                    builder.LIZIZ.LJII = true;
                    C1883600z0V.LIZLLL(builder.LIZ());
                } else {
                    smallEmojiPopHelper2.LIZJ();
                    EmojiViewHelper.LIZ(smallEmojiPopHelper2.LIZJ(), baseEmoji);
                }
            } else {
                EmojiResHelper.Companion.getClass();
                String strLJFF = EmojiResHelper.Companion.LIZ().LJFF(text);
                if (strLJFF != null && C0HQ8.LJIILL(strLJFF)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("file://");
                    sb.append(strLJFF);
                    String strRelease = StringBuilderCache.release(sb);
                    LoadParams.Builder builder2 = new LoadParams.Builder(smallEmojiPopHelper2.LIZJ());
                    LoadParams loadParams3 = builder2.LIZIZ;
                    loadParams3.LIZJ = strRelease;
                    loadParams3.LJIIJ = "small_animate_emoji";
                    builder2.LIZJ(Bitmap.Config.ARGB_8888);
                    LoadParams loadParams4 = builder2.LIZIZ;
                    loadParams4.LJI = true;
                    loadParams4.LJII = true;
                    C1883600z0V.LIZLLL(builder2.LIZ());
                } else {
                    smallEmojiPopHelper2.LIZJ();
                    EmojiViewHelper.LIZ(smallEmojiPopHelper2.LIZJ(), baseEmoji);
                }
            }
        } else {
            smallEmojiPopHelper2.LIZJ();
            EmojiViewHelper.LIZ(smallEmojiPopHelper2.LIZJ(), baseEmoji);
        }
        BaseEmoji baseEmoji2 = c1739530vG8.LIZIZ;
        String str = baseEmoji2.LJ;
        if (str != null && str.length() != 0) {
            smallEmojiPopHelper2.LIZIZ().setText(baseEmoji2.LJ);
        } else {
            String text2 = baseEmoji2.getText();
            if (text2 != null) {
                strSubstring = text2.substring(1, baseEmoji2.getText().length() - 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            } else {
                strSubstring = null;
            }
            smallEmojiPopHelper2.LIZIZ().setText(strSubstring);
        }
        smallEmojiPopHelper2.LIZIZ().setVisibility(0);
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(c1739530vG8.LIZ, iArr);
        int i3 = iArr[0];
        int i4 = iArr[1];
        int screenWidth = ScreenUtils.getScreenWidth(C1740710vI2.LIZJ());
        int screenHeight = ScreenUtils.getScreenHeight(C1740710vI2.LIZJ());
        if (smallEmojiPopHelper2.LIZ.getResources().getConfiguration().orientation == 2) {
            z2 = true;
            screenHeight = screenWidth;
            screenWidth = screenHeight;
        } else {
            z2 = false;
        }
        String str2 = smallEmojiPopHelper2.LJII;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("screenWidth=");
        sb2.append(screenWidth);
        sb2.append(",screenHeight=");
        sb2.append(screenHeight);
        IMLog.LIZIZ(str2, StringBuilderCache.release(sb2));
        int iDip2Px2 = (int) UIUtils.dip2Px(smallEmojiPopHelper2.LIZ, 19.0f);
        int iDip2Px3 = screenWidth - ((int) UIUtils.dip2Px(smallEmojiPopHelper2.LIZ, 49.0f));
        int iDip2Px4 = screenWidth - ((int) UIUtils.dip2Px(smallEmojiPopHelper2.LIZ, 158.0f));
        int iDip2Px5 = screenHeight - ((int) UIUtils.dip2Px(smallEmojiPopHelper2.LIZ, 88.0f));
        EmojiChooseParams emojiChooseParams4 = c1739530vG8.LJI;
        if (emojiChooseParams4 != null) {
            boolValueOf = Boolean.valueOf(emojiChooseParams4.hasChatWallpaperSet);
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE) && i3 > iDip2Px4 && i4 > iDip2Px5) {
            return true;
        }
        int iDip2Px6 = (int) UIUtils.dip2Px(smallEmojiPopHelper2.LIZ, 20.0f);
        if (i3 <= iDip2Px2) {
            IMLog.LIZIZ(smallEmojiPopHelper2.LJII, "left");
            i2 = -i3;
            iDip2Px = (int) UIUtils.dip2Px(smallEmojiPopHelper2.LIZ, 24.0f);
        } else if (i3 >= iDip2Px3) {
            IMLog.LIZIZ(smallEmojiPopHelper2.LJII, "right");
            int i5 = smallEmojiPopHelper2.LJFF;
            i2 = (screenWidth - i5) - i3;
            iDip2Px = i5 - ((int) UIUtils.dip2Px(smallEmojiPopHelper2.LIZ, 44.0f));
        } else if (i3 > iDip2Px2 && i3 < iDip2Px3) {
            IMLog.LIZIZ(smallEmojiPopHelper2.LJII, "mid");
            i2 = (-(smallEmojiPopHelper2.LJFF - c1739530vG8.LIZ.getWidth())) / 2;
            iDip2Px = (smallEmojiPopHelper2.LJFF - iDip2Px6) / 2;
        } else {
            iDip2Px = 0;
            i2 = 0;
        }
        int i6 = i3 + i2;
        int iDip2Px7 = i4 - smallEmojiPopHelper2.LJI;
        if (z2) {
            iDip2Px7 -= (int) UIUtils.dip2Px(smallEmojiPopHelper2.LIZ, 27.0f);
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(smallEmojiPopHelper2.LJ(), c1739530vG8.LIZ, smallEmojiPopHelper2.LJ().LIZIZ, i6, iDip2Px7);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.emo1.pop2.sma93", "ada1pop1posands", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        ViewGroup.LayoutParams layoutParams2 = smallEmojiPopHelper2.LIZ().getLayoutParams();
        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            marginLayoutParams.setMarginStart(iDip2Px);
            marginLayoutParams.topMargin = smallEmojiPopHelper2.LJI - ((int) UIUtils.dip2Px(smallEmojiPopHelper2.LIZ, 17.0f));
        }
        smallEmojiPopHelper2.LJ().update(smallEmojiPopHelper2.LJFF, smallEmojiPopHelper2.LJI);
        return true;
    }
}
