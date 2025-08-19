package kotlin.jvm.internal;

import X.C0JDC;
import android.app.Activity;
import android.graphics.Bitmap;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgReader;
import com.bytedance.bdp.app.miniapp.pkg.base.TTAPkgFile;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.subscribe.feed.SubscribeFeedModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.SubscribeFeedTemplateModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.business.subscribe.feed.SubscribeFeedServiceImpl;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.minigame.merge.miniapp.subscribe.feed.SubscribeFeedDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes4.dex */
public class ALambdaS4S1600000_11 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS4S1600000_11 aLambdaS4S1600000_11) {
        FragmentActivity fragmentActivity;
        final SubscribeFeedServiceImpl subscribeFeedServiceImpl = (SubscribeFeedServiceImpl) aLambdaS4S1600000_11.l6;
        final C0JDC c0jdc = (C0JDC) aLambdaS4S1600000_11.l2;
        C0JDC c0jdc2 = new C0JDC() { // from class: X.0JDA
            @Override // X.C0JDC
            public final void onDialogShowResult(int i, String errMsg) {
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                subscribeFeedServiceImpl.curSubscribeFeedDialog = null;
                c0jdc.onDialogShowResult(i, errMsg);
            }
        };
        SubscribeFeedDialog subscribeFeedDialog = new SubscribeFeedDialog(((SubscribeFeedServiceImpl) aLambdaS4S1600000_11.l6).getAppContext(), c0jdc2, aLambdaS4S1600000_11.s0, (SubscribeFeedModel) aLambdaS4S1600000_11.l4, (SubscribeFeedTemplateModel) aLambdaS4S1600000_11.l5, (Bitmap) aLambdaS4S1600000_11.l3);
        Activity activity = (Activity) aLambdaS4S1600000_11.l1;
        SubscribeFeedServiceImpl subscribeFeedServiceImpl2 = (SubscribeFeedServiceImpl) aLambdaS4S1600000_11.l6;
        if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
            subscribeFeedDialog.show(fragmentActivity.getSupportFragmentManager(), (String) null);
            subscribeFeedServiceImpl2.curSubscribeFeedDialog = subscribeFeedDialog;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("current activity is ");
            sb.append(activity);
            BdpLogger.d("SubscribeFeedCardService", StringBuilderCache.release(sb));
            c0jdc2.onDialogShowResult(10, "get current activity failed");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS4S1600000_11 aLambdaS4S1600000_11) {
        boolean z;
        boolean z2;
        try {
            ((PkgReader) aLambdaS4S1600000_11.l1).getPkgInfo();
            PkgReader pkgReader = (PkgReader) ((Ref.ObjectRef) aLambdaS4S1600000_11.l4).element;
            if (pkgReader != null) {
                pkgReader.getPkgInfo();
            }
            TTAPkgFile tTAPkgFileFindFileSync = ((PkgReader) aLambdaS4S1600000_11.l1).findFileSync("preload-modules.json");
            if (((GameTimeline) aLambdaS4S1600000_11.l6).isPerformanceTest()) {
                GameTimeline gameTimeline = (GameTimeline) aLambdaS4S1600000_11.l6;
                String str = aLambdaS4S1600000_11.s0;
                String str2 = (String) ((Ref.ObjectRef) aLambdaS4S1600000_11.l2).element;
                String str3 = (String) ((Ref.ObjectRef) aLambdaS4S1600000_11.l5).element;
                String str4 = (String) ((Ref.ObjectRef) aLambdaS4S1600000_11.l3).element;
                if (tTAPkgFileFindFileSync != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                GameTimeline.LJIIIZ(gameTimeline, str, str2, str3, str4, z2, gameTimeline.getMainPkgSize((PkgReader) aLambdaS4S1600000_11.l1), null, 64);
            } else {
                GameTimeline gameTimeline2 = (GameTimeline) aLambdaS4S1600000_11.l6;
                String str5 = aLambdaS4S1600000_11.s0;
                String str6 = (String) ((Ref.ObjectRef) aLambdaS4S1600000_11.l2).element;
                String str7 = (String) ((Ref.ObjectRef) aLambdaS4S1600000_11.l5).element;
                String str8 = (String) ((Ref.ObjectRef) aLambdaS4S1600000_11.l3).element;
                if (tTAPkgFileFindFileSync != null) {
                    z = true;
                } else {
                    z = false;
                }
                GameTimeline.LJIIIZ(gameTimeline2, str5, str6, str7, str8, z, 0L, null, 96);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.rep1.gam53.GameTimeline$pkgLoadEvent$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS4S1600000_11(SubscribeFeedServiceImpl subscribeFeedServiceImpl, String str, SubscribeFeedModel subscribeFeedModel, SubscribeFeedTemplateModel subscribeFeedTemplateModel, Bitmap bitmap, C0JDC c0jdc, Activity activity, int i) {
        super(0);
        this.$t = i;
        this.l6 = subscribeFeedServiceImpl;
        this.s0 = str;
        this.l4 = subscribeFeedModel;
        this.l5 = subscribeFeedTemplateModel;
        this.l3 = bitmap;
        this.l2 = c0jdc;
        this.l1 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS4S1600000_11(PkgReader pkgReader, PkgReader pkgReader2, Ref.ObjectRef<PkgReader> objectRef, GameTimeline gameTimeline, String str, Ref.ObjectRef<String> objectRef2, Ref.ObjectRef<String> objectRef3, Ref.ObjectRef<String> objectRef4) {
        super(0);
        this.$t = objectRef4;
        this.l1 = pkgReader;
        this.l4 = pkgReader2;
        this.l6 = objectRef;
        this.s0 = gameTimeline;
        this.l2 = str;
        this.l5 = objectRef2;
        this.l3 = objectRef3;
    }
}
