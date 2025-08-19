package com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.ui;

import X.AnonymousClass0701;
import X.C07JV;
import X.C07JX;
import X.C1883907Ji;
import X.C1897407On;
import X.InterfaceC1162204Zt;
import X.InterfaceC1784806s7;
import Y.AConsumerS91S0100000_3;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.OverScrollRecyclerView;
import com.bytedance.android.livesdk.chatroom.ui.SSLinearLayoutManager;
import com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.ui.ITabView;
import com.bytedance.android.livesdkapi.depend.model.live.RoomKt;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class MultiCameraPage implements ITabView {
    public final ViewGroup LIZ;
    public final DataCenter LIZIZ;
    public final ITabView.Scene LIZJ;
    public final Function0<Unit> LIZLLL;
    public final OverScrollRecyclerView LJ;
    public final Lazy LJFF;
    public boolean LJI;
    public final CompositeDisposable LJII;

    @Override // com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.ui.ITabView
    public final void onVisible() {
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.ui.ITabView
    public final OverScrollRecyclerView view() {
        return this.LJ;
    }

    public final MultiCameraAdapter LIZ() {
        return (MultiCameraAdapter) this.LJFF.getValue();
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.ui.ITabView
    public final void onDestroy() {
        this.LJII.clear();
        this.LJI = true;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.ui.ITabView
    public final void LIZIZ() {
        int iLJIIJ;
        int iLJIIJ2;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtCameraId;
        OverScrollRecyclerView overScrollRecyclerView = this.LJ;
        int i = 1;
        if (C1897407On.LIZ[this.LIZJ.ordinal()] == 1) {
            i = 0;
        }
        overScrollRecyclerView.setLayoutManager(new SSLinearLayoutManager(this.LIZ.getContext(), i));
        this.LJ.setAdapter(LIZ());
        OverScrollRecyclerView overScrollRecyclerView2 = this.LJ;
        final ITabView.Scene scene = this.LIZJ;
        overScrollRecyclerView2.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.07Os
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int i2 = C1897807Or.LIZ[scene.ordinal()];
                if (i2 != 1) {
                    if (i2 != 2 && i2 != 3 && i2 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return;
                }
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                int itemCount = this.LIZ().getItemCount() - 1;
                if (childAdapterPosition == 0) {
                    outRect.left = UtilityKotlinExtentionsKt.LJIIJ(16);
                    outRect.right = UtilityKotlinExtentionsKt.LJIIJ(6);
                } else if (childAdapterPosition == itemCount) {
                    outRect.left = UtilityKotlinExtentionsKt.LJIIJ(6);
                    outRect.right = UtilityKotlinExtentionsKt.LJIIJ(16);
                } else {
                    outRect.left = UtilityKotlinExtentionsKt.LJIIJ(6);
                    outRect.right = UtilityKotlinExtentionsKt.LJIIJ(6);
                }
            }
        });
        this.LJ.setUpOverScroll();
        LIZJ();
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(this.LIZIZ, null);
        if (c07jvLJIJI != null && (interfaceC1162204ZtCameraId = c07jvLJIJI.cameraId()) != null) {
            LIZLLL(interfaceC1162204ZtCameraId.getValue().longValue());
            Disposable disposableSubscribe = interfaceC1162204ZtCameraId.onValueChanged().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 887), 576));
            if (disposableSubscribe != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.LJII);
            }
        }
        ITabView.Scene scene2 = this.LIZJ;
        if (scene2 == ITabView.Scene.SCENE_PORTRAIT_VERTICAL || scene2 == ITabView.Scene.SCENE_PAD_LANDSCAPE) {
            this.LJ.setPadding(UtilityKotlinExtentionsKt.LJIIJ(8), 0, UtilityKotlinExtentionsKt.LJIIJ(8), 0);
        }
        if (this.LIZJ == ITabView.Scene.SCENE_LANDSCAPE) {
            if (C1883907Ji.LIZIZ(C1883907Ji.LJ(this.LIZIZ))) {
                iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(4);
            } else {
                iLJIIJ = 0;
            }
            if (RoomKt.LIZ(C1883907Ji.LJ(this.LIZIZ))) {
                iLJIIJ2 = UtilityKotlinExtentionsKt.LJIIJ(24);
            } else {
                iLJIIJ2 = 0;
            }
            this.LJ.setPadding(0, iLJIIJ, iLJIIJ2, 0);
        }
        InterfaceC1784806s7 interfaceC1784806s7LIZ = C07JX.LIZ(this.LIZIZ);
        if (interfaceC1784806s7LIZ != null) {
            RxUtilKt.LIZIZ(interfaceC1784806s7LIZ.bE().onEvent().subscribe(new AConsumerS91S0100000_3(this, 575)), this.LJII);
        }
        this.LJ.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.07Ou
            public boolean a = true;

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView, int i2) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                this.b.LIZ().LLLLL();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrolled(RecyclerView recyclerView, int i2, int i3) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                if (this.a) {
                    this.b.LIZ().LLLLL();
                    this.a = false;
                }
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:189:0x0337, code lost:
    
        r8.notifyItemChanged(r8.g, "SELECTED");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            Method dump skipped, instructions count: 843
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.ui.MultiCameraPage.LIZJ():void");
    }

    public final void LIZLLL(long j) {
        MultiCameraAdapter multiCameraAdapterLIZ = LIZ();
        ALambdaS887S0100000_3 aLambdaS887S0100000_3 = new ALambdaS887S0100000_3(this, 889);
        multiCameraAdapterLIZ.getClass();
        if (j == 0) {
            multiCameraAdapterLIZ.LLLLLIL(aLambdaS887S0100000_3, 0, 0L);
            return;
        }
        Iterator it = ((ArrayList) multiCameraAdapterLIZ.d).iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (((VSCameraInfo) it.next()).cameraId == j) {
                    break;
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() < 0) {
            return;
        }
        multiCameraAdapterLIZ.LLLLLIL(aLambdaS887S0100000_3, numValueOf.intValue(), j);
    }

    public MultiCameraPage(ViewGroup container, DataCenter dataCenter, ITabView.Scene scene, Function0<Unit> dismissAction) throws Throwable {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(dismissAction, "dismissAction");
        this.LIZ = container;
        this.LIZIZ = dataCenter;
        this.LIZJ = scene;
        this.LIZLLL = dismissAction;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(container.getContext()), R.layout.__res_0x7f0d3ee0, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.OverScrollRecyclerView");
        this.LJ = (OverScrollRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.LJFF = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS834S0100000_3(this, 390));
        this.LJII = new CompositeDisposable();
    }
}
