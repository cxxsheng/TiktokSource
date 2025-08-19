package kotlin.jvm.internal;

import X.AnonymousClass0701;
import X.C07JV;
import X.C0AKA;
import X.C1603590ris;
import X.C1608130rqC;
import X.C1621630sBy;
import X.C1634600sWt;
import X.C1634620sWv;
import X.C268590AXu;
import android.content.Context;
import android.widget.TextView;
import com.bytedance.android.live.base.model.data.TemplatePhotoJumpDetail;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.profit.lottery.LotteryIconModel;
import com.bytedance.android.live.profit.lottery.LotteryScope;
import com.bytedance.android.live.profit.redpacket.RedPacketIconModel;
import com.bytedance.android.live.profit.redpacket.RedPacketScope;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.CompositeImagePreviewDialog;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.LikeEggPSTopView;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.manager.LikeEggManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes27.dex */
public class ALambdaS16S0401000_32 extends Lambda implements Function1 {
    public final int $t;
    public int i4;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS16S0401000_32 aLambdaS16S0401000_32, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue > 10000) {
            ((TextView) aLambdaS16S0401000_32.l2).setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a57b, String.valueOf(iIntValue / 10000)));
        } else {
            ((TextView) aLambdaS16S0401000_32.l2).setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a57a, String.valueOf(iIntValue)));
        }
        if (!((Ref.BooleanRef) aLambdaS16S0401000_32.l0).element) {
            LotteryIconModel lotteryIconModel = (LotteryIconModel) aLambdaS16S0401000_32.l3;
            StringBuilder sb = StringBuilderCache.get();
            sb.append((Object) ((TextView) aLambdaS16S0401000_32.l1).getText());
            sb.append((Object) ((TextView) aLambdaS16S0401000_32.l2).getText());
            lotteryIconModel.k = StringBuilderCache.release(sb);
            LotteryScope lotteryScope = ((LotteryIconModel) aLambdaS16S0401000_32.l3).f;
            int i = C1634620sWv.LIZ;
            int i2 = C1634620sWv.LIZ;
            String strValueOf = String.valueOf(aLambdaS16S0401000_32.i4);
            long jLJIIZILJ = ((LotteryIconModel) aLambdaS16S0401000_32.l3).LJIIZILJ(aLambdaS16S0401000_32.i4);
            LotteryIconModel lotteryIconModel2 = (LotteryIconModel) aLambdaS16S0401000_32.l3;
            C1634600sWt.LIZLLL(lotteryScope, i2, strValueOf, jLJIIZILJ, lotteryIconModel2.k, lotteryIconModel2.l);
            ((Ref.BooleanRef) aLambdaS16S0401000_32.l0).element = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS16S0401000_32 aLambdaS16S0401000_32, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue > 10000) {
            ((TextView) aLambdaS16S0401000_32.l2).setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11ad60, String.valueOf(iIntValue / 10000)));
        } else {
            ((TextView) aLambdaS16S0401000_32.l2).setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11ad5f, String.valueOf(iIntValue)));
        }
        if (!((Ref.BooleanRef) aLambdaS16S0401000_32.l0).element) {
            RedPacketIconModel redPacketIconModel = (RedPacketIconModel) aLambdaS16S0401000_32.l3;
            StringBuilder sb = StringBuilderCache.get();
            sb.append((Object) ((TextView) aLambdaS16S0401000_32.l1).getText());
            sb.append((Object) ((TextView) aLambdaS16S0401000_32.l2).getText());
            redPacketIconModel.w = StringBuilderCache.release(sb);
            RedPacketScope redPacketScope = ((RedPacketIconModel) aLambdaS16S0401000_32.l3).f;
            int i = C1634620sWv.LIZ;
            int i2 = C1634620sWv.LIZIZ;
            String strValueOf = String.valueOf(aLambdaS16S0401000_32.i4);
            long jLJIIZILJ = ((RedPacketIconModel) aLambdaS16S0401000_32.l3).LJIIZILJ(aLambdaS16S0401000_32.i4);
            RedPacketIconModel redPacketIconModel2 = (RedPacketIconModel) aLambdaS16S0401000_32.l3;
            C1634600sWt.LIZLLL(redPacketScope, i2, strValueOf, jLJIIZILJ, redPacketIconModel2.w, redPacketIconModel2.x);
            ((Ref.BooleanRef) aLambdaS16S0401000_32.l0).element = true;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v28, types: [T, java.util.HashMap, java.util.LinkedHashMap] */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS16S0401000_32 aLambdaS16S0401000_32, Object obj) {
        TemplatePhotoJumpDetail.TemplateInfo templateInfo;
        String nickName;
        boolean zAreEqual;
        String str;
        User userLJJIJIL;
        TemplatePhotoJumpDetail templatePhotoJumpDetail;
        List<TemplatePhotoJumpDetail.TemplateInfo> validTemplates;
        String path = (String) obj;
        Intrinsics.checkNotNullParameter(path, "path");
        CompositeImagePreviewDialog compositeImagePreviewDialog = ((LikeEggPSTopView) aLambdaS16S0401000_32.l3).LJIILL;
        if (compositeImagePreviewDialog != null) {
            compositeImagePreviewDialog.startShowAnim();
        }
        ((Function0) aLambdaS16S0401000_32.l1).invoke();
        LikeEggPSTopView likeEggPSTopView = (LikeEggPSTopView) aLambdaS16S0401000_32.l3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("photo picked with template ");
        sb.append(aLambdaS16S0401000_32.i4);
        String strRelease = StringBuilderCache.release(sb);
        likeEggPSTopView.getClass();
        C1603590ris.LIZ(strRelease);
        C1608130rqC.LIZIZ("livesdk_vs_photo_album_select", new LinkedHashMap());
        C0AKA c0aka = ((C268590AXu) aLambdaS16S0401000_32.l2).g;
        String str2 = null;
        if (c0aka != null && (templatePhotoJumpDetail = c0aka.c) != null && (validTemplates = templatePhotoJumpDetail.getValidTemplates()) != null) {
            templateInfo = (TemplatePhotoJumpDetail.TemplateInfo) CollectionsKt___CollectionsKt.getOrNull(validTemplates, aLambdaS16S0401000_32.i4);
        } else {
            templateInfo = null;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(((LikeEggPSTopView) aLambdaS16S0401000_32.l3).LJIILIIL, null);
        if (c07jvLJIJI != null && (userLJJIJIL = c07jvLJIJI.LJJIJIL()) != null) {
            nickName = userLJJIJIL.getNickName();
        } else {
            nickName = null;
        }
        if (templateInfo != null) {
            str2 = templateInfo.replaceContent;
        }
        if (templateInfo != null) {
            zAreEqual = Intrinsics.areEqual(templateInfo.supportReplace, Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        String str3 = "";
        if (zAreEqual && str2 != null && str2.length() > 0 && nickName != null && nickName.length() > 0) {
            ?? linkedHashMap = new LinkedHashMap();
            if (str2 == null) {
                str2 = "";
            }
            if (nickName == null) {
                nickName = "";
            }
            linkedHashMap.put(str2, nickName);
            objectRef.element = linkedHashMap;
        }
        if (templateInfo != null && (str = templateInfo.templateId) != null) {
            str3 = str;
        }
        ALambdaS45S2200000_32 aLambdaS45S2200000_32 = new ALambdaS45S2200000_32((LikeEggPSTopView) aLambdaS16S0401000_32.l3, (LikeEggPSTopView) str3, path, (String) objectRef, (Ref.ObjectRef<Map<String, String>>) 1);
        LikeEggPSTopView likeEggPSTopView2 = (LikeEggPSTopView) aLambdaS16S0401000_32.l3;
        CompositeImagePreviewDialog compositeImagePreviewDialog2 = likeEggPSTopView2.LJIILL;
        if (compositeImagePreviewDialog2 != null) {
            compositeImagePreviewDialog2.setConfirmAction(new ALambdaS47S0301000_32(likeEggPSTopView2, (C268590AXu) aLambdaS16S0401000_32.l2, aLambdaS16S0401000_32.i4, (Context) aLambdaS16S0401000_32.l0, 8));
        }
        LikeEggPSTopView likeEggPSTopView3 = (LikeEggPSTopView) aLambdaS16S0401000_32.l3;
        CompositeImagePreviewDialog compositeImagePreviewDialog3 = likeEggPSTopView3.LJIILL;
        if (compositeImagePreviewDialog3 != null) {
            compositeImagePreviewDialog3.setCancelAction(new ALambdaS68S0301000_32(likeEggPSTopView3, (Context) aLambdaS16S0401000_32.l0, (C268590AXu) aLambdaS16S0401000_32.l2, aLambdaS16S0401000_32.i4, 3));
        }
        CompositeImagePreviewDialog compositeImagePreviewDialog4 = ((LikeEggPSTopView) aLambdaS16S0401000_32.l3).LJIILL;
        if (compositeImagePreviewDialog4 != null) {
            compositeImagePreviewDialog4.setRetryAction(aLambdaS45S2200000_32);
        }
        aLambdaS45S2200000_32.invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v28, types: [T, java.util.HashMap, java.util.LinkedHashMap] */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS16S0401000_32 aLambdaS16S0401000_32, Object obj) {
        TemplatePhotoJumpDetail.TemplateInfo templateInfo;
        String nickName;
        boolean zAreEqual;
        String str;
        User userLJJIJIL;
        TemplatePhotoJumpDetail templatePhotoJumpDetail;
        List<TemplatePhotoJumpDetail.TemplateInfo> validTemplates;
        String path = (String) obj;
        Intrinsics.checkNotNullParameter(path, "path");
        CompositeImagePreviewDialog compositeImagePreviewDialog = ((LikeEggManager) aLambdaS16S0401000_32.l3).LJI;
        if (compositeImagePreviewDialog != null) {
            compositeImagePreviewDialog.startShowAnim();
        }
        ((Function0) aLambdaS16S0401000_32.l1).invoke();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("photo picked with template ");
        sb.append(aLambdaS16S0401000_32.i4);
        ALogger.d("LikeEggManager", StringBuilderCache.release(sb));
        C1608130rqC.LIZIZ("livesdk_vs_photo_album_select", new LinkedHashMap());
        C0AKA c0aka = ((C268590AXu) aLambdaS16S0401000_32.l2).g;
        String str2 = null;
        if (c0aka != null && (templatePhotoJumpDetail = c0aka.c) != null && (validTemplates = templatePhotoJumpDetail.getValidTemplates()) != null) {
            templateInfo = (TemplatePhotoJumpDetail.TemplateInfo) CollectionsKt___CollectionsKt.getOrNull(validTemplates, aLambdaS16S0401000_32.i4);
        } else {
            templateInfo = null;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(((LikeEggManager) aLambdaS16S0401000_32.l3).LIZIZ, null);
        if (c07jvLJIJI != null && (userLJJIJIL = c07jvLJIJI.LJJIJIL()) != null) {
            nickName = userLJJIJIL.getNickName();
        } else {
            nickName = null;
        }
        if (templateInfo != null) {
            str2 = templateInfo.replaceContent;
        }
        if (templateInfo != null) {
            zAreEqual = Intrinsics.areEqual(templateInfo.supportReplace, Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        String str3 = "";
        if (zAreEqual && str2 != null && str2.length() > 0 && nickName != null && nickName.length() > 0) {
            ?? linkedHashMap = new LinkedHashMap();
            if (str2 == null) {
                str2 = "";
            }
            if (nickName == null) {
                nickName = "";
            }
            linkedHashMap.put(str2, nickName);
            objectRef.element = linkedHashMap;
        }
        if (templateInfo != null && (str = templateInfo.templateId) != null) {
            str3 = str;
        }
        ALambdaS45S2200000_32 aLambdaS45S2200000_32 = new ALambdaS45S2200000_32(str3, path, (String) objectRef, (Ref.ObjectRef<Map<String, String>>) aLambdaS16S0401000_32.l3, (LikeEggManager) 2);
        LikeEggManager likeEggManager = (LikeEggManager) aLambdaS16S0401000_32.l3;
        CompositeImagePreviewDialog compositeImagePreviewDialog2 = likeEggManager.LJI;
        if (compositeImagePreviewDialog2 != null) {
            compositeImagePreviewDialog2.setConfirmAction(new ALambdaS47S0301000_32((C268590AXu) aLambdaS16S0401000_32.l2, aLambdaS16S0401000_32.i4, (Context) aLambdaS16S0401000_32.l0, likeEggManager, 9));
        }
        LikeEggManager likeEggManager2 = (LikeEggManager) aLambdaS16S0401000_32.l3;
        CompositeImagePreviewDialog compositeImagePreviewDialog3 = likeEggManager2.LJI;
        if (compositeImagePreviewDialog3 != null) {
            compositeImagePreviewDialog3.setCancelAction(new ALambdaS68S0301000_32(likeEggManager2, (Context) aLambdaS16S0401000_32.l0, (C268590AXu) aLambdaS16S0401000_32.l2, aLambdaS16S0401000_32.i4, 4));
        }
        CompositeImagePreviewDialog compositeImagePreviewDialog4 = ((LikeEggManager) aLambdaS16S0401000_32.l3).LJI;
        if (compositeImagePreviewDialog4 != null) {
            compositeImagePreviewDialog4.setRetryAction(aLambdaS45S2200000_32);
        }
        aLambdaS45S2200000_32.invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS16S0401000_32(LikeEggManager likeEggManager, LikeEggManager likeEggManager2, Function0<Unit> function0, int i, C268590AXu c268590AXu, Context context) {
        super(1);
        this.$t = context;
        this.l3 = likeEggManager;
        this.l1 = likeEggManager2;
        this.i4 = function0;
        this.l2 = i;
        this.l0 = c268590AXu;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S0401000_32(TextView textView, Ref.BooleanRef booleanRef, RedPacketIconModel redPacketIconModel, TextView textView2, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = textView;
        this.l0 = booleanRef;
        this.l3 = redPacketIconModel;
        this.l1 = textView2;
        this.i4 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS16S0401000_32(TextView textView, Ref.BooleanRef booleanRef, LotteryIconModel lotteryIconModel, TextView textView2, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = textView;
        this.l0 = booleanRef;
        this.l3 = lotteryIconModel;
        this.l1 = textView2;
        this.i4 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS16S0401000_32(LikeEggPSTopView likeEggPSTopView, LikeEggPSTopView likeEggPSTopView2, Function0<Unit> function0, int i, C268590AXu c268590AXu, Context context) {
        super(1);
        this.$t = context;
        this.l3 = likeEggPSTopView;
        this.l1 = likeEggPSTopView2;
        this.i4 = function0;
        this.l2 = i;
        this.l0 = c268590AXu;
    }
}
