package kotlin.jvm.internal;

import X.C1734970v8m;
import X.C1735060v8v;
import X.C2256361DDb;
import X.C2256471DDm;
import X.C676260QXt;
import X.C677850Qbc;
import X.InterfaceC2239781Cej;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.viewpager2.widget.ViewPager2;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.mangguo.answer.IMGuessFacialFragment;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ecg.BBoxEcgDialog;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectListDialogFragment;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.nb.FriendOnlineColdLaunchNotificationWidgetNB;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.music.model.RecentMusicData;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.recent.RecentMusicManager;
import com.ss.android.ugc.aweme.shortvideo.model.MusicWaveBean;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.musicprovider.network.MainThreadMusicDownloadListener;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes44.dex */
public class ALambdaS172S1200000_48 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            default:
                return null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.String] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS172S1200000_48 aLambdaS172S1200000_48) {
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS172S1200000_48.l1;
        IMGuessFacialFragment iMGuessFacialFragment = (IMGuessFacialFragment) aLambdaS172S1200000_48.l2;
        String str = aLambdaS172S1200000_48.s0;
        iMGuessFacialFragment.getClass();
        objectRef.element = IMGuessFacialFragment.EV(str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.String] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS172S1200000_48 aLambdaS172S1200000_48) {
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS172S1200000_48.l1;
        IMGuessFacialFragment iMGuessFacialFragment = (IMGuessFacialFragment) aLambdaS172S1200000_48.l2;
        String str = aLambdaS172S1200000_48.s0;
        iMGuessFacialFragment.getClass();
        objectRef.element = IMGuessFacialFragment.EV(str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.String] */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS172S1200000_48 aLambdaS172S1200000_48) {
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS172S1200000_48.l1;
        IMGuessFacialFragment iMGuessFacialFragment = (IMGuessFacialFragment) aLambdaS172S1200000_48.l2;
        String str = aLambdaS172S1200000_48.s0;
        iMGuessFacialFragment.getClass();
        objectRef.element = IMGuessFacialFragment.EV(str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.String] */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS172S1200000_48 aLambdaS172S1200000_48) {
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS172S1200000_48.l1;
        IMGuessFacialFragment iMGuessFacialFragment = (IMGuessFacialFragment) aLambdaS172S1200000_48.l2;
        String str = aLambdaS172S1200000_48.s0;
        iMGuessFacialFragment.getClass();
        objectRef.element = IMGuessFacialFragment.EV(str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS172S1200000_48 aLambdaS172S1200000_48) {
        ((MainThreadMusicDownloadListener) aLambdaS172S1200000_48.l2).LIZ.LIZ(aLambdaS172S1200000_48.s0, (MusicWaveBean) aLambdaS172S1200000_48.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS172S1200000_48 aLambdaS172S1200000_48) {
        BBoxEcgDialog bBoxEcgDialog = (BBoxEcgDialog) aLambdaS172S1200000_48.l2;
        bBoxEcgDialog.isSending = false;
        TextView textView = bBoxEcgDialog.sendText;
        if (textView != null) {
            textView.setText("send");
        }
        View view = ((BBoxEcgDialog) aLambdaS172S1200000_48.l2).sendBg;
        if (view != null) {
            view.setBackgroundResource(R.drawable.__res_0x7f082641);
        }
        Context context = ((BBoxEcgDialog) aLambdaS172S1200000_48.l2).getContext();
        if (context != null) {
            String str = aLambdaS172S1200000_48.s0;
            Exception exc = (Exception) aLambdaS172S1200000_48.l1;
            C677850Qbc c677850Qbc = new C677850Qbc();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("failed: msg:");
            sb.append(str);
            sb.append("  e:");
            sb.append(exc);
            sb.append(' ');
            c677850Qbc.LIZ.LIZ = StringBuilderCache.release(sb);
            c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
            CreativeStyleToastFactory.LIZ(context, c677850Qbc).show();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS172S1200000_48 aLambdaS172S1200000_48) {
        LightInteractionService lightInteractionService = LightInteractionService.LIZIZ;
        C1735060v8v c1735060v8v = new C1735060v8v();
        c1735060v8v.LJFF(((FriendOnlineColdLaunchNotificationWidgetNB) aLambdaS172S1200000_48.l2).c);
        c1735060v8v.LJIILIIL(((IMUser) aLambdaS172S1200000_48.l1).getUid());
        c1735060v8v.LJI(new C1734970v8m("click_inner_push", aLambdaS172S1200000_48.s0, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("push_type", "online_friend")), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("push_type", "online_friend")), null, false, false, null, null, false, null, null, null, null, null, null, null, 0, null, null, 1048560));
        lightInteractionService.LIZJ(c1735060v8v.LIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS172S1200000_48 aLambdaS172S1200000_48) {
        int currentItem;
        Integer numLIZJ;
        try {
            Integer num = (Integer) aLambdaS172S1200000_48.l1;
            if (num != null) {
                currentItem = num.intValue();
            } else {
                ViewPager2 viewPager2 = ((EffectListDialogFragment) aLambdaS172S1200000_48.l2).viewPager;
                if (viewPager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                    viewPager2 = null;
                }
                currentItem = viewPager2.getCurrentItem();
            }
            IMLog.i("mango/setCurrent, after refresh onPageSelected " + currentItem + ", thread = " + ThreadMethodProxy.currentThread().getName() + ", from = " + aLambdaS172S1200000_48.s0);
            if (currentItem >= 0 && currentItem < ((EffectListDialogFragment) aLambdaS172S1200000_48.l2).dataList.size()) {
                C2256471DDm c2256471DDm = ((EffectListDialogFragment) aLambdaS172S1200000_48.l2).dataList.get(currentItem);
                EffectListDialogFragment effectListDialogFragment = (EffectListDialogFragment) aLambdaS172S1200000_48.l2;
                C2256471DDm c2256471DDm2 = c2256471DDm;
                DuxTextView duxTextView = effectListDialogFragment.descMain;
                if (duxTextView != null) {
                    duxTextView.setText(c2256471DDm2.LIZ.LJI());
                }
                DuxTextView duxTextView2 = effectListDialogFragment.descSub;
                if (duxTextView2 != null) {
                    duxTextView2.setText(c2256471DDm2.LIZ.LJFF());
                }
                String strLJFF = c2256471DDm2.LIZ.LJFF();
                if (strLJFF != null && strLJFF.length() != 0) {
                    DuxTextView duxTextView3 = effectListDialogFragment.descSub;
                    if (duxTextView3 != null) {
                        duxTextView3.setVisibility(0);
                    }
                } else {
                    DuxTextView duxTextView4 = effectListDialogFragment.descSub;
                    if (duxTextView4 != null) {
                        duxTextView4.setVisibility(8);
                    }
                }
                C2256361DDb c2256361DDbLIZ = c2256471DDm2.LIZ.LIZ();
                if (c2256361DDbLIZ != null && (numLIZJ = c2256361DDbLIZ.LIZJ()) != null && numLIZJ.intValue() == 1) {
                    DuxButton duxButton = effectListDialogFragment.shootButton;
                    if (duxButton != null) {
                        duxButton.setAlpha(0.34f);
                    }
                } else {
                    DuxButton duxButton2 = effectListDialogFragment.shootButton;
                    if (duxButton2 != null) {
                        duxButton2.setAlpha(1.0f);
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.med.man10.EffectListDialogFragment$setUIByPosition$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.i("mango/setCurrent, error = " + e);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS172S1200000_48 aLambdaS172S1200000_48) {
        int musicRecType;
        String mid = ((MusicBuzModel) aLambdaS172S1200000_48.l1).getMusic().getMid();
        if (mid != null) {
            RecentMusicManager recentMusicManager = (RecentMusicManager) aLambdaS172S1200000_48.l2;
            String str = aLambdaS172S1200000_48.s0;
            recentMusicManager.getClass();
            if (str == null) {
                musicRecType = 0;
            } else if (Intrinsics.areEqual(str, "single_song")) {
                musicRecType = 7;
            } else if (Intrinsics.areEqual(str, "edit_page_auto_load")) {
                musicRecType = 5;
            } else {
                musicRecType = 6;
            }
            Iterator<RecentMusicData> it = recentMusicManager.LIZJ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                RecentMusicData next = it.next();
                if (Intrinsics.areEqual(next.getMusicId(), mid)) {
                    recentMusicManager.LIZJ.remove(next);
                    if (Intrinsics.areEqual(str, "edit_page_recent") || Intrinsics.areEqual(str, "shoot_page_recent")) {
                        musicRecType = next.getMusicRecType();
                    }
                }
            }
            if (musicRecType == 5) {
                Iterator<RecentMusicData> it2 = recentMusicManager.LIZJ.iterator();
                int i = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    RecentMusicData next2 = it2.next();
                    if (next2.getMusicRecType() == 5 && (i = i + 1) == 2) {
                        recentMusicManager.LIZJ.remove(next2);
                        break;
                    }
                }
            }
            recentMusicManager.LIZJ.add(0, new RecentMusicData(mid, musicRecType));
            if (recentMusicManager.LIZJ.size() > 100) {
                recentMusicManager.LIZJ.remove(100);
            }
            Iterator it3 = ((ArrayList) recentMusicManager.LIZLLL).iterator();
            while (it3.hasNext()) {
                ((InterfaceC2239781Cej) it3.next()).LIZ();
            }
            String json = GsonProtectorUtils.toJson(new Gson(), recentMusicManager.LIZJ);
            Object value = recentMusicManager.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((Keva) value).storeString(recentMusicManager.LIZIZ, json);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS172S1200000_48(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, IMGuessFacialFragment iMGuessFacialFragment, String str) {
        super(0);
        this.$t = str;
        this.l1 = objectRef;
        this.l2 = objectRef2;
        this.s0 = iMGuessFacialFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS172S1200000_48(FriendOnlineColdLaunchNotificationWidgetNB friendOnlineColdLaunchNotificationWidgetNB, IMUser iMUser, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = friendOnlineColdLaunchNotificationWidgetNB;
        this.l1 = iMUser;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS172S1200000_48(MusicBuzModel musicBuzModel, RecentMusicManager recentMusicManager, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = musicBuzModel;
        this.l2 = recentMusicManager;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS172S1200000_48(Integer num, EffectListDialogFragment effectListDialogFragment, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = num;
        this.l2 = effectListDialogFragment;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS172S1200000_48(MainThreadMusicDownloadListener mainThreadMusicDownloadListener, String str, MusicWaveBean musicWaveBean, int i) {
        super(0);
        this.$t = i;
        this.l2 = mainThreadMusicDownloadListener;
        this.s0 = str;
        this.l1 = musicWaveBean;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS172S1200000_48(BBoxEcgDialog bBoxEcgDialog, String str, Exception exc, int i) {
        super(0);
        this.$t = i;
        this.l2 = bBoxEcgDialog;
        this.s0 = str;
        this.l1 = exc;
    }
}
