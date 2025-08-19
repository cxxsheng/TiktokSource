package com.ss.android.ugc.aweme.im.business.readedpage.hades.interactors;

import X.AbstractC1707130uPs;
import X.AbstractC1707180uPx;
import X.C0FEA;
import X.C0ITK;
import X.C1707170uPw;
import X.C1708980uSr;
import X.C1709480uTf;
import X.C1711270uWY;
import X.C1711650uXA;
import X.C1711660uXB;
import X.C1712640uYl;
import X.C1727890uxM;
import X.C1736990vC2;
import X.C409300FuX;
import X.C531270Klm;
import X.C559490LqC;
import X.C574620MYv;
import X.C576640Mcl;
import android.content.Context;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.hardware.Hardware;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.abtest.IMLazyDownloadResources;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.readedpage.hades.view.HadesItemView;
import com.ss.android.ugc.aweme.im.business.readedpage.lazy.DmLikeExprViewWrapper;
import com.ss.android.ugc.aweme.im.commonresource.CommonResourceManager;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABNewDiggAnimatorInfoSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.DiggAnimatorInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.view.ChatDiggLayout;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class LikeClickInteractor {
    public final AbstractC1707130uPs LIZ;
    public C1707170uPw LIZIZ;
    public final Context LIZJ;
    public final C1711650uXA LIZLLL;
    public final C0ITK LJ;
    public final Lazy LJFF;
    public ChatDiggLayout LJI;

    public void LIZJ(Context context, String str) {
        throw null;
    }

    public void LJII(boolean z) {
        throw null;
    }

    public final boolean LIZ() {
        Message message = this.LIZ.LIZIZ;
        if (message == null || C1711270uWY.LIZ(this.LIZJ, message.getConversationId())) {
            return true;
        }
        BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
        if ((baseContentLIZ != null && C1709480uTf.LIZ(baseContentLIZ) && !message.isSelf()) || !C574620MYv.LIZJ(message, true)) {
            return true;
        }
        return false;
    }

    public final void LJ() {
        if (LIZ()) {
            IMLog iMLog = IMLog.LIZ;
        } else {
            Pair<Boolean, C1711660uXB> pairLIZIZ = LIZIZ();
            LIZLLL(pairLIZIZ.getFirst().booleanValue(), pairLIZIZ.getSecond(), true);
        }
    }

    public final void LJFF() {
        if (LIZ()) {
            IMLog iMLog = IMLog.LIZ;
        } else {
            Pair<Boolean, C1711660uXB> pairLIZIZ = LIZIZ();
            LIZLLL(pairLIZIZ.getFirst().booleanValue(), pairLIZIZ.getSecond(), false);
        }
    }

    public final Pair<Boolean, C1711660uXB> LIZIZ() {
        AbstractC1707130uPs abstractC1707130uPs = this.LIZ;
        abstractC1707130uPs.LIZJ();
        if (!abstractC1707130uPs.LIZLLL("[爱心]")) {
            return new Pair<>(Boolean.FALSE, new C1711660uXB(-1, -1, null));
        }
        this.LIZ.LIZJ();
        String key = C1712640uYl.LIZ("[爱心]");
        C1707170uPw c1707170uPw = this.LIZIZ;
        if (c1707170uPw != null) {
            Intrinsics.checkNotNullParameter(key, "key");
            DmLikeExprViewWrapper dmLikeExprViewWrapper = (DmLikeExprViewWrapper) c1707170uPw.getParentView();
            if (dmLikeExprViewWrapper != null) {
                AbstractC1707180uPx abstractC1707180uPx = dmLikeExprViewWrapper.a;
                if (abstractC1707180uPx == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contentView");
                    abstractC1707180uPx = null;
                }
                HadesItemView hadesItemViewLIZ = abstractC1707180uPx.LIZ(key);
                if (hadesItemViewLIZ != null && hadesItemViewLIZ.getEmojiIconView().getVisibility() == 0 && hadesItemViewLIZ.getEmojiIconView().isShown()) {
                    RemoteImageView emojiIconView = hadesItemViewLIZ.getEmojiIconView();
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(emojiIconView, iArr);
                    Rect rect = new Rect();
                    int i = iArr[0];
                    rect.set(i, iArr[1], emojiIconView.getWidth() + i, iArr[1] + emojiIconView.getHeight());
                    iArr[0] = iArr[0] + (emojiIconView.getWidth() / 2);
                    int height = iArr[1] + (emojiIconView.getHeight() / 2);
                    iArr[1] = height;
                    return new Pair<>(Boolean.TRUE, new C1711660uXB(iArr[0], height, rect));
                }
            }
        }
        return new Pair<>(Boolean.FALSE, new C1711660uXB(-1, -1, null));
    }

    public final boolean LJI(C1711660uXB c1711660uXB) {
        Rect rect = c1711660uXB.LIZJ;
        if (rect == null) {
            return true;
        }
        View view = (View) InjectionViewModelKt.LIZIZ(this.LIZJ, "recycler_view");
        if (view == null) {
            return false;
        }
        Rect rect2 = new Rect();
        view.getGlobalVisibleRect(rect2);
        return Rect.intersects(rect, rect2);
    }

    public LikeClickInteractor(AbstractC1707130uPs hadesRoom, C1707170uPw c1707170uPw, Context itemContext) {
        FragmentActivity fragmentActivity;
        ViewModelProvider viewModelProviderLIZIZ;
        Intrinsics.checkNotNullParameter(hadesRoom, "hadesRoom");
        Intrinsics.checkNotNullParameter(itemContext, "itemContext");
        this.LIZ = hadesRoom;
        this.LIZIZ = c1707170uPw;
        this.LIZJ = itemContext;
        this.LIZLLL = new C1711650uXA();
        C0ITK c0itk = null;
        if ((itemContext instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) itemContext) != null && (viewModelProviderLIZIZ = C1727890uxM.LIZIZ(fragmentActivity)) != null) {
            c0itk = (C0ITK) viewModelProviderLIZIZ.get(C0ITK.class);
        }
        this.LJ = c0itk;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 709));
        this.LJI = (ChatDiggLayout) InjectionViewModelKt.LIZIZ(itemContext, "chatDiggLayout");
    }

    public final void LIZLLL(boolean z, C1711660uXB c1711660uXB, boolean z2) {
        long jLongValue;
        View parentView;
        int iLIZ;
        DiggAnimatorInfo diggAnimatorInfoLIZ;
        int i = c1711660uXB.LIZ;
        int i2 = c1711660uXB.LIZIZ;
        AbstractC1707130uPs abstractC1707130uPs = this.LIZ;
        abstractC1707130uPs.LIZJ();
        boolean zLIZLLL = abstractC1707130uPs.LIZLLL("[爱心]");
        if (zLIZLLL && !z2) {
            IMLog.i("单击取消点赞");
            LJII(z2);
            return;
        }
        ABNewDiggAnimatorInfoSetting.LIZ.getClass();
        Lazy lazy = ABNewDiggAnimatorInfoSetting.LIZJ;
        Long lLIZJ = ((C409300FuX) lazy.getValue()).LIZJ();
        if (lLIZJ != null) {
            jLongValue = lLIZJ.longValue();
        } else {
            jLongValue = 35;
        }
        if (z2 && jLongValue > 0) {
            AhaUtil.Companion.getClass();
            Hardware.LIZ.vibrate().getClass();
            C559490LqC.LIZIZ(jLongValue);
        }
        Long lValueOf = null;
        int i3 = 2;
        if (!z) {
            IMLog.i("点赞icon未展示");
            if (!zLIZLLL) {
                AbstractC1707130uPs abstractC1707130uPs2 = this.LIZ;
                Message message = abstractC1707130uPs2.LIZIZ;
                if (message != null) {
                    abstractC1707130uPs2.LIZJ();
                    C1708980uSr.LJIIJJI(message, "[爱心]", this.LIZ);
                }
                AbstractC1707130uPs abstractC1707130uPs3 = this.LIZ;
                abstractC1707130uPs3.LIZJ();
                boolean zLJ = abstractC1707130uPs3.LJ("[爱心]");
                C0ITK c0itk = this.LJ;
                if (c0itk != null) {
                    Message message2 = this.LIZ.LIZIZ;
                    if (message2 != null) {
                        lValueOf = Long.valueOf(message2.getMsgId());
                    }
                    if (!zLJ) {
                        i3 = 1;
                    }
                    if (lValueOf != null) {
                        lValueOf.longValue();
                        c0itk.a.put(lValueOf, Integer.valueOf(i3));
                    }
                }
                LJII(z2);
                return;
            }
            return;
        }
        if (zLIZLLL && !z2) {
            C1707170uPw c1707170uPw = this.LIZIZ;
            if (c1707170uPw != null) {
                c1707170uPw.LIZLLL(C0FEA.LIZ(R.string.__res_0x7f113bf9));
                return;
            }
            return;
        }
        if (i < 0 || i2 < 0) {
            int[] iArr = new int[2];
            C1707170uPw c1707170uPw2 = this.LIZIZ;
            if (c1707170uPw2 != null && (parentView = c1707170uPw2.getParentView()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(parentView, iArr);
            }
            i = iArr[0];
            i2 = iArr[1];
        }
        if (LJI(c1711660uXB)) {
            final C1711650uXA c1711650uXA = this.LIZLLL;
            c1711650uXA.getClass();
            C1736990vC2 c1736990vC2 = CommonResourceManager.LIZ;
            CommonResourceManager.SceneFrom sceneFrom = CommonResourceManager.SceneFrom.SCENE_STRATEGY;
            String strLIZ = CommonResourceManager.LIZ("digg_animation", sceneFrom.getValue());
            if (System.currentTimeMillis() - c1711650uXA.LIZ < ((C409300FuX) lazy.getValue()).LIZIZ()) {
                iLIZ = ABNewDiggAnimatorInfoSetting.LIZ(c1711650uXA.LIZIZ);
            } else {
                iLIZ = ABNewDiggAnimatorInfoSetting.LIZ(0);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("nextAnimatorName = ");
            sb.append(iLIZ);
            IMLog.i(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strLIZ);
            sb2.append('/');
            sb2.append(iLIZ);
            sb2.append("/data.json");
            String strRelease = StringBuilderCache.release(sb2);
            c1711650uXA.LIZ = System.currentTimeMillis();
            if (new File(strRelease).exists()) {
                c1711650uXA.LIZIZ = iLIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("digg_animation");
                sb3.append('_');
                sb3.append(c1711650uXA.LIZIZ);
                C531270Klm.LJ(StringBuilderCache.release(sb3), true);
                diggAnimatorInfoLIZ = new DiggAnimatorInfo(strRelease);
            } else {
                c1711650uXA.LIZIZ = 0;
                C531270Klm.LJ("digg_animation", false);
                IMLog2.LJIIJ(IMModuleTag.DISK_OPT, " 升级后的点赞动画 未下载完毕", null);
                if (IMLazyDownloadResources.LIZ()) {
                    final long jElapsedRealtime = SystemClock.elapsedRealtime();
                    if (!c1711650uXA.LIZJ) {
                        c1711650uXA.LIZJ = true;
                        CommonResourceManager.LIZIZ("digg_animation", sceneFrom.getValue(), new Function2<Boolean, String, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.readedpage.hades.interactors.LikeClickCounter$tryDownloadDiggAnimatorInfo$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str) {
                                boolean zBooleanValue = bool.booleanValue();
                                c1711650uXA.LIZJ = false;
                                IMModuleTag iMModuleTag = IMModuleTag.DISK_OPT;
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("tryDownloadDiggAnimatorInfo duration = ");
                                sb4.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
                                sb4.append(" success = ");
                                sb4.append(zBooleanValue);
                                sb4.append(", msg = ");
                                sb4.append(str);
                                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb4), null);
                                return Unit.INSTANCE;
                            }
                        });
                    }
                }
                diggAnimatorInfoLIZ = C1711650uXA.LIZ();
            }
            if (this.LJI == null) {
                this.LJI = (ChatDiggLayout) InjectionViewModelKt.LIZIZ(this.LIZJ, "chatDiggLayout");
            }
            if (diggAnimatorInfoLIZ != null) {
                ChatDiggLayout chatDiggLayout = this.LJI;
                if (chatDiggLayout != null) {
                    chatDiggLayout.LIZIZ(i, i2, diggAnimatorInfoLIZ);
                }
            } else {
                ChatDiggLayout chatDiggLayout2 = this.LJI;
                if (chatDiggLayout2 != null) {
                    chatDiggLayout2.LIZ(i, i2);
                }
            }
        }
        C1707170uPw c1707170uPw3 = this.LIZIZ;
        if (c1707170uPw3 == null) {
            return;
        }
        c1707170uPw3.LIZLLL(C0FEA.LIZ(R.string.__res_0x7f114b6f));
    }
}
