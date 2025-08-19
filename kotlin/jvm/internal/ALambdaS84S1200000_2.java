package kotlin.jvm.internal;

import X.C0HJN;
import X.C1460105gq;
import X.C361001Lp;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.EditText;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.broadcast.utils.KeyRoomInfoUtilForSaas;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.room.share.summersinging.GroupPhotoShareLayoutViewHolder;
import com.bytedance.android.livesdk.chatroom.ui.EditIntroductionFragment;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.payment.guide.PaymentPaySuccessGuideUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public class ALambdaS84S1200000_2 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS84S1200000_2 aLambdaS84S1200000_2, Object obj) {
        final Bitmap bitmap = (Bitmap) obj;
        final EditIntroductionFragment editIntroductionFragment = (EditIntroductionFragment) aLambdaS84S1200000_2.l2;
        EditText editText = editIntroductionFragment.mEditView;
        if (editText != null) {
            final Function2 function2 = (Function2) aLambdaS84S1200000_2.l1;
            final String str = aLambdaS84S1200000_2.s0;
            TimonTransmit.android_view_View_post(editText, new Runnable() { // from class: X.05ER
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Resources resources;
                    int measuredWidth;
                    FragmentActivity activity = editIntroductionFragment.getActivity();
                    if (activity != null) {
                        resources = activity.getResources();
                    } else {
                        resources = null;
                    }
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, bitmap);
                    int intrinsicWidth = bitmapDrawable.getIntrinsicWidth();
                    EditText editText2 = editIntroductionFragment.mEditView;
                    if (editText2 != null) {
                        measuredWidth = editText2.getMeasuredWidth();
                    } else {
                        measuredWidth = 0;
                    }
                    int intrinsicHeight = bitmapDrawable.getIntrinsicHeight();
                    if (intrinsicWidth >= 0 && measuredWidth > 0) {
                        intrinsicHeight = (int) (measuredWidth * (bitmapDrawable.getIntrinsicHeight() / intrinsicWidth));
                        intrinsicWidth = measuredWidth;
                    }
                    bitmapDrawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
                    function2.invoke(str, bitmapDrawable);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS84S1200000_2 aLambdaS84S1200000_2, Object obj) {
        C361001Lp c361001Lp = (C361001Lp) obj;
        if (c361001Lp != null) {
            Activity activity = (Activity) aLambdaS84S1200000_2.l1;
            String str = aLambdaS84S1200000_2.s0;
            Intrinsics.checkNotNull(str);
            KeyRoomInfoUtilForSaas.LIZ(c361001Lp, activity, str);
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f119d60);
        }
        ((Function0) aLambdaS84S1200000_2.l2).invoke();
        KeyRoomInfoUtilForSaas.LIZIZ = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS84S1200000_2 aLambdaS84S1200000_2, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ToastUtil.centerToast(R.string.__res_0x7f11999d);
        ((GroupPhotoShareLayoutViewHolder) aLambdaS84S1200000_2.l2).LIZ.requestDismiss();
        C0HJN.LJ((Context) aLambdaS84S1200000_2.l1, aLambdaS84S1200000_2.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS84S1200000_2 aLambdaS84S1200000_2, Object obj) {
        UrlModel avatarThumb;
        IMUser iMUser = (IMUser) obj;
        HashMap map = (HashMap) aLambdaS84S1200000_2.l1;
        UrlModel avatarThumb2 = null;
        if (map != null) {
            String str = aLambdaS84S1200000_2.s0;
            if (str == null) {
                str = "";
            }
            if (iMUser != null) {
                avatarThumb = iMUser.getAvatarThumb();
            } else {
                avatarThumb = null;
            }
            map.put(str, avatarThumb);
        }
        Function1 function1 = (Function1) aLambdaS84S1200000_2.l2;
        if (function1 != null) {
            if (iMUser != null) {
                avatarThumb2 = iMUser.getAvatarThumb();
            }
            function1.invoke(avatarThumb2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS84S1200000_2 aLambdaS84S1200000_2, Object obj) {
        DuxPopupNotice it = (DuxPopupNotice) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        PaymentPaySuccessGuideUtil paymentPaySuccessGuideUtil = PaymentPaySuccessGuideUtil.LIZ;
        Activity activity = (Activity) aLambdaS84S1200000_2.l1;
        String str = aLambdaS84S1200000_2.s0;
        C1460105gq c1460105gq = (C1460105gq) aLambdaS84S1200000_2.l2;
        paymentPaySuccessGuideUtil.getClass();
        PaymentPaySuccessGuideUtil.LIZ(activity, str, c1460105gq);
        it.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS84S1200000_2(Activity activity, String str, C1460105gq c1460105gq, int i) {
        super(1);
        this.$t = i;
        this.l1 = activity;
        this.s0 = str;
        this.l2 = c1460105gq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS84S1200000_2(GroupPhotoShareLayoutViewHolder groupPhotoShareLayoutViewHolder, Context context, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = groupPhotoShareLayoutViewHolder;
        this.l1 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS84S1200000_2(Activity activity, Activity activity2, String str, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = activity;
        this.s0 = activity2;
        this.l2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS84S1200000_2(HashMap map, HashMap<String, UrlModel> map2, String str, Function1<? super UrlModel, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = map;
        this.s0 = map2;
        this.l2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS84S1200000_2(EditIntroductionFragment editIntroductionFragment, EditIntroductionFragment editIntroductionFragment2, Function2<? super String, ? super Drawable, Unit> function2, String str) {
        super(1);
        this.$t = str;
        this.l2 = editIntroductionFragment;
        this.l1 = editIntroductionFragment2;
        this.s0 = function2;
    }
}
