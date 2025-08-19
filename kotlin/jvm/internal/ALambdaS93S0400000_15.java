package kotlin.jvm.internal;

import X.C1621630sBy;
import X.C639440Ovr;
import X.C641740OzZ;
import X.C648480POx;
import X.C648490POy;
import X.InterfaceC639050OvE;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.v2.mediacore.VideoAudioEffectCoreManager;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.nativecode.NativeBlurFilter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes8.dex */
public class ALambdaS93S0400000_15 extends Lambda implements Function1 {
    public final int $t;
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
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS93S0400000_15 aLambdaS93S0400000_15, Object obj) {
        InterfaceC639050OvE it = (InterfaceC639050OvE) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((VideoAudioEffectCoreManager) aLambdaS93S0400000_15.l3).LJIIJ((PreviewWidgetContext) aLambdaS93S0400000_15.l1, (C639440Ovr) aLambdaS93S0400000_15.l0, (StartLiveViewModel) aLambdaS93S0400000_15.l2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS93S0400000_15 aLambdaS93S0400000_15, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        ((C648480POx) aLambdaS93S0400000_15.l3).LJII.put(((Ref.ObjectRef) aLambdaS93S0400000_15.l0).element, bitmap);
        C648480POx c648480POx = (C648480POx) aLambdaS93S0400000_15.l3;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) aLambdaS93S0400000_15.l1;
        C641740OzZ c641740OzZ = (C641740OzZ) aLambdaS93S0400000_15.l2;
        String str = (String) ((Ref.ObjectRef) aLambdaS93S0400000_15.l0).element;
        Intrinsics.checkNotNull(bitmap);
        c648480POx.LIZJ(iLinkPlayerInfoBridge, c641740OzZ, str, bitmap, true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS93S0400000_15 aLambdaS93S0400000_15, Object obj) {
        ALogger.e("VideoTalkAudioMixerV2", (Throwable) obj);
        C648480POx c648480POx = (C648480POx) aLambdaS93S0400000_15.l3;
        c648480POx.LJII.put(((Ref.ObjectRef) aLambdaS93S0400000_15.l0).element, c648480POx.LJIIIZ);
        C648480POx c648480POx2 = (C648480POx) aLambdaS93S0400000_15.l3;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) aLambdaS93S0400000_15.l1;
        C641740OzZ c641740OzZ = (C641740OzZ) aLambdaS93S0400000_15.l2;
        String str = (String) ((Ref.ObjectRef) aLambdaS93S0400000_15.l0).element;
        Bitmap bitmap = c648480POx2.LJIIIZ;
        Intrinsics.checkNotNullExpressionValue(bitmap, "access$getEmptyBaseBitmap$p(...)");
        c648480POx2.LIZJ(iLinkPlayerInfoBridge, c641740OzZ, str, bitmap, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS93S0400000_15 aLambdaS93S0400000_15, Object obj) throws JSONException {
        Ref.IntRef intRef = (Ref.IntRef) aLambdaS93S0400000_15.l1;
        int i = intRef.element;
        if (i <= 0) {
            Disposable disposable = ((KtvRoomViewModel) aLambdaS93S0400000_15.l3).n;
            if (disposable != null) {
                disposable.dispose();
            }
            ((KtvRoomViewModel) aLambdaS93S0400000_15.l3).Zk1((MusicPanel) aLambdaS93S0400000_15.l2);
        } else {
            int i2 = i - 1;
            intRef.element = i2;
            ((Function1) aLambdaS93S0400000_15.l0).invoke(Integer.valueOf(i2));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS93S0400000_15 aLambdaS93S0400000_15, Object obj) {
        int i;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        Bitmap it = (Bitmap) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C648480POx c648480POx = (C648480POx) aLambdaS93S0400000_15.l3;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) aLambdaS93S0400000_15.l1;
        C648490POy c648490POy = (C648490POy) ((Ref.ObjectRef) aLambdaS93S0400000_15.l0).element;
        c648480POx.getClass();
        int i2 = c648490POy.LIZLLL;
        int i3 = c648490POy.LJ;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i2 - (i2 % 16), i3 - (i3 % 16), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
        int i4 = c648490POy.LIZLLL;
        int i5 = c648490POy.LJ;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(it, i4 - (i4 % 16), i5 - (i5 % 16), false);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
        NativeBlurFilter.iterativeBoxBlur(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, 4, 30);
        int i6 = c648490POy.LIZLLL;
        int i7 = c648490POy.LJ;
        canvas.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, (Rect) null, new Rect(0, 0, i6 - (i6 % 16), i7 - (i7 % 16)), c648480POx.LJ);
        int i8 = c648490POy.LIZLLL;
        int i9 = i8 - (i8 % 16);
        int i10 = c648490POy.LJ;
        int i11 = i10 - (i10 % 16);
        if (i9 > i11) {
            i = i11;
        } else {
            i = i9;
        }
        float f = i * c648490POy.LIZ;
        float f2 = 2;
        float f3 = (i9 - f) / f2;
        float f4 = (i11 - f) / f2;
        canvas.drawBitmap(C1621630sBy.LJII(it), (Rect) null, new Rect((int) f3, (int) f4, (int) (f + f3), (int) (f + f4)), c648480POx.LJ);
        if (iLinkPlayerInfoBridge.getSilenceStatus() != 0) {
            int i12 = c648490POy.LIZLLL;
            int i13 = c648490POy.LIZLLL;
            canvas.drawBitmap(c648480POx.LJIIL, (Rect) null, new Rect((i12 - (i12 % 16)) - 40, 5, (i13 - (i13 % 16)) - 5, 40), c648480POx.LJ);
        }
        if (c648480POx.LJIIJJI == null) {
            int i14 = c648490POy.LIZLLL;
            int i15 = i14 - (i14 % 16);
            try {
                Drawable drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086236);
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i15, 16, Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                Canvas canvas2 = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                drawableLJIIJJI.setBounds(0, 0, canvas2.getWidth(), canvas2.getHeight());
                drawableLJIIJJI.draw(canvas2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.vid5.ut.vid208", "gtebgbit", "java/lang/Exception", ProfileManager.VERSION);
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = null;
            }
            c648480POx.LJIIJJI = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        }
        Bitmap bitmap = c648480POx.LJIIJJI;
        if (bitmap != null) {
            int i16 = c648490POy.LJ;
            int i17 = i16 - (i16 % 16);
            int i18 = c648490POy.LIZLLL;
            canvas.drawBitmap(bitmap, (Rect) null, new Rect(0, i17 - 32, (i18 - (i18 % 16)) * 2, i17 * 2), c648480POx.LJ);
        }
        c648480POx.LJ.setTextSize(20.0f);
        c648480POx.LJ.setColor(-1);
        IBaseUser user = iLinkPlayerInfoBridge.getUser();
        Intrinsics.checkNotNull(user);
        String nickName = user.getNickName();
        Intrinsics.checkNotNullExpressionValue(nickName, "<get-nickName>(...)");
        if (nickName.length() >= 10) {
            StringBuilder sb = StringBuilderCache.get();
            IBaseUser user2 = iLinkPlayerInfoBridge.getUser();
            Intrinsics.checkNotNull(user2);
            String nickName2 = user2.getNickName();
            Intrinsics.checkNotNullExpressionValue(nickName2, "<get-nickName>(...)");
            String strSubstring = nickName2.substring(0, 9);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(strSubstring);
            sb.append("...");
            nickName = StringBuilderCache.release(sb);
        }
        Intrinsics.checkNotNull(nickName);
        int i19 = c648490POy.LJ;
        canvas.drawText(nickName, 6.0f, (i19 - (i19 % 16)) - 10.0f, c648480POx.LJ);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS93S0400000_15(C648480POx c648480POx, C648480POx c648480POx2, ILinkPlayerInfoBridge iLinkPlayerInfoBridge, C641740OzZ c641740OzZ, Ref.ObjectRef<C648490POy> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l3 = c648480POx;
        this.l1 = c648480POx2;
        this.l2 = iLinkPlayerInfoBridge;
        this.l0 = c641740OzZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS93S0400000_15(VideoAudioEffectCoreManager videoAudioEffectCoreManager, PreviewWidgetContext previewWidgetContext, C639440Ovr c639440Ovr, StartLiveViewModel startLiveViewModel, int i) {
        super(1);
        this.$t = i;
        this.l3 = videoAudioEffectCoreManager;
        this.l1 = previewWidgetContext;
        this.l0 = c639440Ovr;
        this.l2 = startLiveViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS93S0400000_15(C648480POx c648480POx, C648480POx c648480POx2, Ref.ObjectRef<String> objectRef, ILinkPlayerInfoBridge iLinkPlayerInfoBridge, C641740OzZ c641740OzZ) {
        super(1);
        this.$t = c641740OzZ;
        this.l3 = c648480POx;
        this.l0 = c648480POx2;
        this.l1 = objectRef;
        this.l2 = iLinkPlayerInfoBridge;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS93S0400000_15(Ref.IntRef intRef, Ref.IntRef intRef2, KtvRoomViewModel ktvRoomViewModel, MusicPanel musicPanel, Function1<? super Integer, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = intRef;
        this.l3 = intRef2;
        this.l2 = ktvRoomViewModel;
        this.l0 = musicPanel;
    }
}
