package kotlin.jvm.internal;

import X.AnonymousClass0701;
import X.AnonymousClass0702;
import X.C070E;
import X.C1428360nAF;
import X.C1792890weC;
import X.C1792960weJ;
import X.C644620PAb;
import X.InterfaceC1960607fN;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.ui.record.VSVideoDataPushThread;
import com.bytedance.android.livesdk.chatroom.ui.record.presenter.QuickInsideRecordPresenter;
import com.bytedance.android.livesdk.utils.AnAnimator;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes34.dex */
public class ALambdaS27S0102000_3 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public int i2;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS27S0102000_3 aLambdaS27S0102000_3, Object obj) {
        AnAnimator play = (AnAnimator) obj;
        Intrinsics.checkNotNullParameter(play, "$this$play");
        play.setTargets(CollectionsKt__CollectionsJVMKt.listOf((View) aLambdaS27S0102000_3.l0));
        play.colors(new int[]{aLambdaS27S0102000_3.i2, aLambdaS27S0102000_3.i1}, AFLambdaS414S0000000_1.get$arr$(1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS27S0102000_3 aLambdaS27S0102000_3, Object obj) {
        long j;
        String nickName;
        IRoom iRoom;
        IBaseUser owner;
        Bitmap bitmap = (Bitmap) obj;
        ALogger.d("QuickRecordBasePresenter", "获取到首帧画面");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (bitmap != null) {
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(byteArrayInputStream, null, options);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.rec.pre.QuickInsideRecordPresenter$audioOpen$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("QuickRecordBasePresenter", "bitmap 配置获取失败");
        }
        ALogger.d("QuickRecordBasePresenter", "开始推画面");
        QuickInsideRecordPresenter quickInsideRecordPresenter = (QuickInsideRecordPresenter) aLambdaS27S0102000_3.l0;
        VSVideoDataPushThread vSVideoDataPushThread = quickInsideRecordPresenter.o;
        if (vSVideoDataPushThread != null) {
            Context context = quickInsideRecordPresenter.a;
            if (AnonymousClass0702.LIZ()) {
                j = 42;
            } else {
                j = 60;
            }
            vSVideoDataPushThread.w = j;
            vSVideoDataPushThread.x = null;
            C070E c070eLJIL = AnonymousClass0701.LJIL();
            DataCenter dataCenter = vSVideoDataPushThread.u;
            if (dataCenter == null || (iRoom = (IRoom) dataCenter.get("data_room")) == null || (owner = iRoom.getOwner()) == null || (nickName = owner.getNickName()) == null) {
                nickName = "";
            }
            vSVideoDataPushThread.v = c070eLJIL.getQuickShotWatermark(context, nickName);
            C1792960weJ.LJFF.set(true);
            try {
                ThreadMethodProxy.start(vSVideoDataPushThread);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.ui.rec.vsv3", "stpus", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.d("VSVideoDataPushThread", "画面录制线程启动失败");
            }
        }
        ALogger.d("QuickRecordBasePresenter", "开始推音频");
        QuickInsideRecordPresenter quickInsideRecordPresenter2 = (QuickInsideRecordPresenter) aLambdaS27S0102000_3.l0;
        C1792890weC c1792890weC = quickInsideRecordPresenter2.n;
        if (c1792890weC != null) {
            Context context2 = quickInsideRecordPresenter2.a;
            int i = options.outWidth;
            int i2 = options.outHeight;
            int i3 = aLambdaS27S0102000_3.i2;
            int i4 = aLambdaS27S0102000_3.i1;
            c1792890weC.w = context2;
            c1792890weC.B = i2;
            c1792890weC.A = i;
            c1792890weC.C = i3;
            c1792890weC.D = i4;
            c1792890weC.E = 16;
            System.currentTimeMillis();
            CopyOnWriteArrayList<C644620PAb> copyOnWriteArrayList = c1792890weC.x;
            if (copyOnWriteArrayList != null) {
                copyOnWriteArrayList.clear();
            }
            C1792960weJ.LJFF.set(true);
            c1792890weC.v.set(false);
            c1792890weC.z = 0;
            try {
                ThreadMethodProxy.start(c1792890weC);
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.a.li.ch.ui.rec.rec1.vsa", "stpus", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.d("VSAudioDataPushThread", "音频录制线程启动失败");
                C1792960weJ.LJFF.set(false);
                CopyOnWriteArrayList<C644620PAb> copyOnWriteArrayList2 = c1792890weC.x;
                if (copyOnWriteArrayList2 != null) {
                    copyOnWriteArrayList2.clear();
                }
                c1792890weC.v.set(false);
                InterfaceC1960607fN interfaceC1960607fN = c1792890weC.u;
                if (interfaceC1960607fN != null) {
                    interfaceC1960607fN.LIZIZ(C1428360nAF.LIZ(e3), c1792890weC.y, e3.getMessage());
                }
            }
        }
        if (bitmap != null) {
            bitmap.recycle();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS27S0102000_3(QuickInsideRecordPresenter quickInsideRecordPresenter, int i, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.l0 = quickInsideRecordPresenter;
        this.i2 = i;
        this.i1 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS27S0102000_3(View view, int i, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.l0 = view;
        this.i2 = i;
        this.i1 = i2;
    }
}
