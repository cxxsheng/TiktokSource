package kotlin.jvm.internal;

import X.AbstractC315820CJl;
import X.C1472130oIq;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C284280AyN;
import X.InterfaceC290340BJl;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.floatwindow.onlinewindow.LinkmicOnlineFloatWindowManager;
import com.bytedance.android.live.liveinteract.linkpanel.list.BaseTalkApplyListPresenter;
import com.bytedance.android.live.livepkaudience.presenter.PkAudienceApplyListPresenter;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementCardListAdapterV2;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.video.KtvVideoManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes52.dex */
public class ALambdaS60S0201000_6 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS60S0201000_6 aLambdaS60S0201000_6, Object obj) {
        ALogger.d(((BaseTalkApplyListPresenter) aLambdaS60S0201000_6.l1).LJI, "update sort setting success");
        ((Function1) aLambdaS60S0201000_6.l0).invoke(Integer.valueOf(aLambdaS60S0201000_6.i2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS60S0201000_6 aLambdaS60S0201000_6, Object obj) {
        ALogger.i(((PkAudienceApplyListPresenter) aLambdaS60S0201000_6.l1).LJFF, "update sort setting success");
        ((Function1) aLambdaS60S0201000_6.l0).invoke(Integer.valueOf(aLambdaS60S0201000_6.i2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS60S0201000_6 aLambdaS60S0201000_6, Object obj) {
        ((KtvVideoManager) aLambdaS60S0201000_6.l1).LJIILL(aLambdaS60S0201000_6.i2, (AbstractC315820CJl) aLambdaS60S0201000_6.l0, (Bitmap) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS60S0201000_6 aLambdaS60S0201000_6, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C1472130oIq) aLambdaS60S0201000_6.l0).b.setChecked(!r1.isChecked());
        if (((C1472130oIq) aLambdaS60S0201000_6.l0).b.isChecked()) {
            InterfaceC290340BJl interfaceC290340BJl = ((ShelfManagementCardListAdapterV2) aLambdaS60S0201000_6.l1).d;
            if (interfaceC290340BJl != null) {
                interfaceC290340BJl.onSelected(aLambdaS60S0201000_6.i2);
            }
        } else {
            InterfaceC290340BJl interfaceC290340BJl2 = ((ShelfManagementCardListAdapterV2) aLambdaS60S0201000_6.l1).d;
            if (interfaceC290340BJl2 != null) {
                interfaceC290340BJl2.LIZ(aLambdaS60S0201000_6.i2);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS60S0201000_6 r11, java.lang.Object r12) throws org.json.JSONException {
        /*
            java.lang.Long r12 = (java.lang.Long) r12
            java.lang.Object r0 = r11.l1
            com.bytedance.android.live.liveinteract.floatwindow.onlinewindow.LinkmicOnlineFloatWindowManager r0 = (com.bytedance.android.live.liveinteract.floatwindow.onlinewindow.LinkmicOnlineFloatWindowManager) r0
            com.bytedance.android.livesdk.floatwindow.LiveFloatWindow r0 = r0.LLF()
            r2 = 0
            if (r0 == 0) goto L98
            com.bytedance.android.livesdk.floatwindow.LiveFloatView r0 = r0.getFloatView()
            if (r0 == 0) goto L98
            android.view.View r1 = r0.getContentView()
        L17:
            boolean r0 = r1 instanceof X.C0CIJ
            if (r0 == 0) goto L1e
            r2 = r1
            X.0CIJ r2 = (X.C0CIJ) r2
        L1e:
            r3 = 8
            if (r2 == 0) goto L36
            int r1 = r11.i2
            r0 = 5
            if (r1 != r0) goto L36
            android.widget.TextView r0 = r2.f1441m
            if (r0 == 0) goto L2e
            r0.setVisibility(r3)
        L2e:
            android.view.ViewGroup r1 = r2.h
            if (r1 == 0) goto L36
            r0 = 0
            r1.setVisibility(r0)
        L36:
            long r4 = r12.longValue()
            int r1 = (int) r4
            int r0 = r11.i2
            if (r1 != r0) goto L7e
            java.lang.Object r4 = r11.l1
            com.bytedance.android.live.liveinteract.floatwindow.onlinewindow.LinkmicOnlineFloatWindowManager r4 = (com.bytedance.android.live.liveinteract.floatwindow.onlinewindow.LinkmicOnlineFloatWindowManager) r4
            boolean r0 = r4.i
            if (r0 != 0) goto L7e
            r5 = 0
            r7 = 0
            r8 = 0
            r9 = 6
            r10 = r7
            com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowManager.DefaultImpls.dismissFloatWindow$default(r4, r5, r7, r8, r9, r10)
            java.lang.Object r2 = r11.l0
            java.lang.Integer r2 = (java.lang.Integer) r2
            com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerKickOutContent$LinkmicActionSource r0 = com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerKickOutContent.LinkmicActionSource.ActionSourceSmallWindowToPKKicked
            int r1 = r0.ordinal()
            if (r2 == 0) goto L62
            int r0 = r2.intValue()
            if (r0 == r1) goto L74
        L62:
            java.lang.Object r2 = r11.l0
            java.lang.Integer r2 = (java.lang.Integer) r2
            com.bytedance.android.live.liveinteract.linksecurity.LinkSecurityApi$CheckAudienceLinkersAction r0 = com.bytedance.android.live.liveinteract.linksecurity.LinkSecurityApi.CheckAudienceLinkersAction.CheckAudienceLinkersAction_Leave
            int r1 = r0.ordinal()
            if (r2 == 0) goto L81
            int r0 = r2.intValue()
            if (r0 != r1) goto L81
        L74:
            java.lang.Object r1 = r11.l1
            com.bytedance.android.live.liveinteract.floatwindow.onlinewindow.LinkmicOnlineFloatWindowManager r1 = (com.bytedance.android.live.liveinteract.floatwindow.onlinewindow.LinkmicOnlineFloatWindowManager) r1
            r0 = 1
            r1.i = r0
            r1.LJLJL()
        L7e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L81:
            java.lang.Object r2 = r11.l1
            com.bytedance.android.live.liveinteract.floatwindow.onlinewindow.LinkmicOnlineFloatWindowManager r2 = (com.bytedance.android.live.liveinteract.floatwindow.onlinewindow.LinkmicOnlineFloatWindowManager) r2
            int r1 = r2.H
            if (r1 == r3) goto L94
            r0 = 12
            if (r1 == r0) goto L94
            r0 = 4
            if (r1 == r0) goto L94
            r0 = 16
            if (r1 != r0) goto L7e
        L94:
            r2.LLLLIILL()
            goto L7e
        L98:
            r1 = r2
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS60S0201000_6.invoke$0(kotlin.jvm.internal.ALambdaS60S0201000_6, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS60S0201000_6 aLambdaS60S0201000_6, Object obj) {
        long jLongValue = ((Number) obj).longValue();
        if (((AtomicInteger) aLambdaS60S0201000_6.l0).get() < aLambdaS60S0201000_6.i2) {
            if (jLongValue == ((C284280AyN) aLambdaS60S0201000_6.l1).LJFF[((AtomicInteger) aLambdaS60S0201000_6.l0).get()].longValue()) {
                C284280AyN c284280AyN = (C284280AyN) aLambdaS60S0201000_6.l1;
                String strValueOf = String.valueOf(jLongValue);
                c284280AyN.getClass();
                HashMap map = new HashMap();
                if (!TextUtils.isEmpty(c284280AyN.LIZIZ().getString("is_ecom"))) {
                    map.put("is_ecom", c284280AyN.LIZIZ().getString("is_ecom", ""));
                }
                map.put("watch_time", strValueOf);
                C2359291HGy.LIZLLL().sendLog("livesdk_watch_seconds", map, C274780Aj3.class, Room.class);
                ((AtomicInteger) aLambdaS60S0201000_6.l0).addAndGet(1);
            }
        } else {
            Disposable disposable = ((C284280AyN) aLambdaS60S0201000_6.l1).LJ;
            if (disposable != null) {
                disposable.dispose();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS60S0201000_6(LinkmicOnlineFloatWindowManager linkmicOnlineFloatWindowManager, int i, Integer num, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = linkmicOnlineFloatWindowManager;
        this.i2 = i;
        this.l0 = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS60S0201000_6(BaseTalkApplyListPresenter baseTalkApplyListPresenter, BaseTalkApplyListPresenter baseTalkApplyListPresenter2, Function1<? super Integer, Unit> function1, int i) {
        super(1);
        this.$t = i;
        this.l1 = baseTalkApplyListPresenter;
        this.l0 = baseTalkApplyListPresenter2;
        this.i2 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS60S0201000_6(AtomicInteger atomicInteger, int i, C284280AyN c284280AyN, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = atomicInteger;
        this.i2 = i;
        this.l1 = c284280AyN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS60S0201000_6(KtvVideoManager ktvVideoManager, int i, AbstractC315820CJl abstractC315820CJl, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = ktvVideoManager;
        this.i2 = i;
        this.l0 = abstractC315820CJl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS60S0201000_6(PkAudienceApplyListPresenter pkAudienceApplyListPresenter, PkAudienceApplyListPresenter pkAudienceApplyListPresenter2, Function1<? super Integer, Unit> function1, int i) {
        super(1);
        this.$t = i;
        this.l1 = pkAudienceApplyListPresenter;
        this.l0 = pkAudienceApplyListPresenter2;
        this.i2 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS60S0201000_6(C1472130oIq c1472130oIq, ShelfManagementCardListAdapterV2 shelfManagementCardListAdapterV2, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c1472130oIq;
        this.l1 = shelfManagementCardListAdapterV2;
        this.i2 = i;
    }
}
