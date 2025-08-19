package kotlin.jvm.internal;

import X.C099G;
import X.C1407705We;
import X.C1729600v07;
import X.C1740710vI2;
import X.C399000Fdv;
import X.C553000Lfj;
import X.C567570M7s;
import X.InterfaceC1709500uTh;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.ItemCoverState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.WallpaperMaskCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.WallpaperMaskState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.backreply.BackReplyCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.backreply.BackReplyState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.EditBackgroundCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.SmartAssistantCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.SmartAssistantState;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.IMEditPreviewFragment;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperPreviewActivity;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperPreviewDialogFragment;
import com.ss.android.ugc.aweme.mob.DetectServiceMob;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public class ALambdaS83S0110000_13 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS83S0110000_13(WallpaperMaskCellLogic wallpaperMaskCellLogic, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = wallpaperMaskCellLogic;
        this.z1 = z;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS83S0110000_13 aLambdaS83S0110000_13, Object obj) {
        WallpaperMaskState setState = (WallpaperMaskState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new WallpaperMaskState(((WallpaperMaskCellLogic) aLambdaS83S0110000_13.l0).canShow(aLambdaS83S0110000_13.z1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS83S0110000_13 aLambdaS83S0110000_13, Object obj) {
        WallpaperMaskState setState = (WallpaperMaskState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(((WallpaperMaskCellLogic) aLambdaS83S0110000_13.l0).canShow(aLambdaS83S0110000_13.z1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS83S0110000_13 aLambdaS83S0110000_13, Object obj) {
        List originList = (List) obj;
        Intrinsics.checkNotNullParameter(originList, "originList");
        if (aLambdaS83S0110000_13.z1) {
            C567570M7s.LIZ.LIZ();
        }
        C567570M7s c567570M7s = C567570M7s.LIZ;
        c567570M7s.getClass();
        List<MyMediaModel> list = C567570M7s.LIZIZ;
        if (((ArrayList) list).isEmpty()) {
            List materialList = (List) ((Function1) aLambdaS83S0110000_13.l0).invoke(originList);
            synchronized (c567570M7s) {
                Intrinsics.checkNotNullParameter(materialList, "materialList");
                ((ArrayList) list).addAll(materialList);
            }
        }
        return originList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS83S0110000_13 aLambdaS83S0110000_13, Object obj) {
        int i;
        Throwable th = (Throwable) obj;
        PopupToast popupToast = ((WallpaperPreviewDialogFragment) aLambdaS83S0110000_13.l0).loadingPopToast;
        if (popupToast != null) {
            popupToast.hidePopupToast();
        }
        if (th instanceof ApiServerException) {
            DuxToast.showText(C1740710vI2.LIZJ(), ((ApiServerException) th).getErrorMsg());
        } else {
            Context contextLIZJ = C1740710vI2.LIZJ();
            if (aLambdaS83S0110000_13.z1) {
                i = R.string.__res_0x7f114d01;
            } else {
                i = R.string.__res_0x7f114cf4;
            }
            DuxToast.showText(contextLIZJ, i);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS83S0110000_13 aLambdaS83S0110000_13, Object obj) {
        String str;
        long j;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        if (aLambdaS83S0110000_13.z1) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        creativeMobEvent.appendParam("status_code", str);
        DetectServiceMob detectServiceMob = (DetectServiceMob) aLambdaS83S0110000_13.l0;
        long j2 = detectServiceMob.LJ;
        long j3 = detectServiceMob.LIZJ;
        if (j2 > j3) {
            j = j2 - j3;
        } else {
            j = -1;
        }
        creativeMobEvent.appendParam("duration", j);
        ((DetectServiceMob) aLambdaS83S0110000_13.l0).LIZ(creativeMobEvent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS83S0110000_13 aLambdaS83S0110000_13, Object obj) {
        String str;
        long j;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        if (aLambdaS83S0110000_13.z1) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        creativeMobEvent.appendParam("status_code", str);
        DetectServiceMob detectServiceMob = (DetectServiceMob) aLambdaS83S0110000_13.l0;
        long j2 = detectServiceMob.LIZLLL;
        long j3 = detectServiceMob.LIZIZ;
        if (j2 > j3) {
            j = j2 - j3;
        } else {
            j = -1;
        }
        creativeMobEvent.appendParam("duration", j);
        ((DetectServiceMob) aLambdaS83S0110000_13.l0).LIZ(creativeMobEvent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS83S0110000_13 aLambdaS83S0110000_13, Object obj) {
        boolean zLJIILIIL;
        BackReplyState setState = (BackReplyState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        Message currentMessage = ((BackReplyCellLogic) aLambdaS83S0110000_13.l0).getCurrentMessage();
        boolean z = aLambdaS83S0110000_13.z1;
        boolean zIsWallpaperFinalSet = ((BackReplyCellLogic) aLambdaS83S0110000_13.l0).getCellInteract().isWallpaperFinalSet();
        InterfaceC1709500uTh interfaceC1709500uThLJJIJIL = ((BackReplyCellLogic) aLambdaS83S0110000_13.l0).getCellInteract().LJJIJIL();
        if (interfaceC1709500uThLJJIJIL != null) {
            zLJIILIIL = interfaceC1709500uThLJJIJIL.LJIILIIL();
        } else {
            zLJIILIIL = false;
        }
        return new BackReplyState(currentMessage, z, false, zIsWallpaperFinalSet, zLJIILIIL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS83S0110000_13 aLambdaS83S0110000_13, Object obj) {
        ItemCoverState setState = (ItemCoverState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new ItemCoverState(aLambdaS83S0110000_13.z1, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((EditBackgroundCellLogic) aLambdaS83S0110000_13.l0).getContext(), R.color.__res_0x7f060040)), null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS83S0110000_13 aLambdaS83S0110000_13, Object obj) {
        SmartAssistantState setState = (SmartAssistantState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new SmartAssistantState(aLambdaS83S0110000_13.z1, C1729600v07.LJIILLIIL(((SmartAssistantCellLogic) aLambdaS83S0110000_13.l0).getCurrentMessage()), C1729600v07.LJIIZILJ(((SmartAssistantCellLogic) aLambdaS83S0110000_13.l0).getCurrentMessage()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS83S0110000_13 aLambdaS83S0110000_13, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        IMEditPreviewFragment iMEditPreviewFragment = (IMEditPreviewFragment) aLambdaS83S0110000_13.l0;
        C1407705We.LIZ(null, null, iMEditPreviewFragment.y, iMEditPreviewFragment.z, iIntValue, false, false, false, true, 224);
        IMEditPreviewFragment iMEditPreviewFragment2 = (IMEditPreviewFragment) aLambdaS83S0110000_13.l0;
        iMEditPreviewFragment2.h = false;
        iMEditPreviewFragment2.PV(iMEditPreviewFragment2.o, "", aLambdaS83S0110000_13.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS83S0110000_13 aLambdaS83S0110000_13, Object obj) {
        int i;
        Throwable th = (Throwable) obj;
        PopupToast popupToast = ((WallpaperPreviewActivity) aLambdaS83S0110000_13.l0).j;
        if (popupToast != null) {
            popupToast.hidePopupToast();
        }
        if (th instanceof ApiServerException) {
            DuxToast.showText(C1740710vI2.LIZJ(), ((ApiServerException) th).getErrorMsg());
        } else {
            Context contextLIZJ = C1740710vI2.LIZJ();
            if (aLambdaS83S0110000_13.z1) {
                i = R.string.__res_0x7f114d01;
            } else {
                i = R.string.__res_0x7f114cf4;
            }
            DuxToast.showText(contextLIZJ, i);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS83S0110000_13 aLambdaS83S0110000_13, Object obj) {
        int i;
        C553000Lfj c553000Lfj = (C553000Lfj) obj;
        PopupToast popupToast = ((WallpaperPreviewActivity) aLambdaS83S0110000_13.l0).j;
        if (popupToast != null) {
            popupToast.hidePopupToast();
        }
        if (c553000Lfj.LIZ) {
            ((WallpaperPreviewActivity) aLambdaS83S0110000_13.l0).setResult(-1);
            EventBusWrapper.post(new C399000Fdv(false));
            ((WallpaperPreviewActivity) aLambdaS83S0110000_13.l0).finish();
        } else {
            Context contextLIZJ = C1740710vI2.LIZJ();
            String string = c553000Lfj.LIZIZ;
            if (string == null) {
                WallpaperPreviewActivity wallpaperPreviewActivity = (WallpaperPreviewActivity) aLambdaS83S0110000_13.l0;
                if (aLambdaS83S0110000_13.z1) {
                    i = R.string.__res_0x7f114d01;
                } else {
                    i = R.string.__res_0x7f114cf4;
                }
                string = wallpaperPreviewActivity.getString(i);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            DuxToast.showText(contextLIZJ, string);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS83S0110000_13 aLambdaS83S0110000_13, Object obj) {
        int i;
        C553000Lfj c553000Lfj = (C553000Lfj) obj;
        PopupToast popupToast = ((WallpaperPreviewDialogFragment) aLambdaS83S0110000_13.l0).loadingPopToast;
        if (popupToast != null) {
            popupToast.hidePopupToast();
        }
        if (c553000Lfj.LIZ) {
            EventBusWrapper.post(new C399000Fdv(true));
            ((WallpaperPreviewDialogFragment) aLambdaS83S0110000_13.l0).dismissAllowingStateLoss();
        } else {
            Context contextLIZJ = C1740710vI2.LIZJ();
            String string = c553000Lfj.LIZIZ;
            if (string == null) {
                WallpaperPreviewDialogFragment wallpaperPreviewDialogFragment = (WallpaperPreviewDialogFragment) aLambdaS83S0110000_13.l0;
                if (aLambdaS83S0110000_13.z1) {
                    i = R.string.__res_0x7f114d01;
                } else {
                    i = R.string.__res_0x7f114cf4;
                }
                string = wallpaperPreviewDialogFragment.getString(i);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            DuxToast.showText(contextLIZJ, string);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS83S0110000_13(boolean z, EditBackgroundCellLogic editBackgroundCellLogic, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = editBackgroundCellLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS83S0110000_13(boolean z, boolean z2, Function1<? super List<? extends C099G>, ? extends List<MyMediaModel>> function1) {
        super(1);
        this.$t = function1;
        this.z1 = z;
        this.l0 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS83S0110000_13(boolean z, DetectServiceMob detectServiceMob, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = detectServiceMob;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS83S0110000_13(boolean z, SmartAssistantCellLogic smartAssistantCellLogic, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = smartAssistantCellLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS83S0110000_13(IMEditPreviewFragment iMEditPreviewFragment, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = iMEditPreviewFragment;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS83S0110000_13(BackReplyCellLogic backReplyCellLogic, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = backReplyCellLogic;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS83S0110000_13(WallpaperPreviewActivity wallpaperPreviewActivity, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = wallpaperPreviewActivity;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS83S0110000_13(WallpaperPreviewDialogFragment wallpaperPreviewDialogFragment, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = wallpaperPreviewDialogFragment;
        this.z1 = z;
    }
}
