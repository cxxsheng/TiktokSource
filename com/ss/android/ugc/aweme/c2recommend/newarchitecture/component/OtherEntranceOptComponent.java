package com.ss.android.ugc.aweme.c2recommend.newarchitecture.component;

import X.C0ME3;
import X.C1B63;
import X.C1B8J;
import X.C552020Le9;
import X.C569070MDm;
import X.C569140MDt;
import X.InterfaceC1231840i3H;
import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.OtherEntranceOptComponent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes6.dex */
public final class OtherEntranceOptComponent extends C1B8J implements InterfaceC1231840i3H {
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 138));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS844S0100000_13(this, 139));

    @Override // X.InterfaceC1231840i3H
    public final void LJIIIIZZ(Integer num) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void LJIIJ(Integer num) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void handlePageResume(boolean z) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void handlePageStop(boolean z) {
    }

    @Override // X.C1B8J
    public final void LJIJ() {
        C0ME3 c0me3LJIILIIL = LJIILIIL();
        c0me3LJIILIIL.WE0(Reflection.getOrCreateKotlinClass(C569140MDt.class), c0me3LJIILIIL.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS897S0100000_13(this, 103));
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        NextLiveData<Aweme> nextLiveData;
        final Aweme value;
        C0ME3 c0me3LJIILIIL;
        C552020Le9 viewContext;
        C1B63 c1b63;
        final RecyclerView recyclerView;
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(view, "view");
        C569070MDm c569070MDm = (C569070MDm) this.c.getValue();
        if (c569070MDm != null && (nextLiveData = c569070MDm.a) != null && (value = nextLiveData.getValue()) != null && (c0me3LJIILIIL = LJIILIIL()) != null && (viewContext = c0me3LJIILIIL.getViewContext()) != null && (c1b63 = viewContext.LIZ) != null && (recyclerView = c1b63.getRecyclerView()) != null && (viewTreeObserver = recyclerView.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0MDu
                public boolean a;

                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    ViewTreeObserver viewTreeObserver2;
                    String string;
                    String desc;
                    NextLiveData<C0MFC> nextLiveData2;
                    RecyclerView recyclerView2 = recyclerView;
                    Aweme aweme = value;
                    OtherEntranceOptComponent otherEntranceOptComponent = this;
                    int childCount = recyclerView2.getChildCount();
                    int i = 0;
                    while (true) {
                        if (i >= childCount) {
                            break;
                        }
                        RecyclerView.ViewHolder childViewHolder = recyclerView2.getChildViewHolder(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView2, i));
                        if (childViewHolder instanceof C2ItemViewHolder) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("继续播 currentData = ");
                            C2ItemViewHolder c2ItemViewHolder = (C2ItemViewHolder) childViewHolder;
                            C2Model mCurrentData = c2ItemViewHolder.getMCurrentData();
                            String aid = null;
                            if (mCurrentData != null) {
                                string = mCurrentData.toString();
                            } else {
                                string = null;
                            }
                            sb.append(string);
                            StringBuilderCache.release(sb);
                            C2Model mCurrentData2 = c2ItemViewHolder.getMCurrentData();
                            if (mCurrentData2 != null && (mCurrentData2 instanceof C1B9D)) {
                                this.a = true;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("继续播：");
                                C1B9D c1b9d = (C1B9D) mCurrentData2;
                                Aweme aweme2 = c1b9d.b;
                                if (aweme2 != null) {
                                    desc = aweme2.getDesc();
                                } else {
                                    desc = null;
                                }
                                sb2.append(desc);
                                StringBuilderCache.release(sb2);
                                Aweme aweme3 = c1b9d.b;
                                if (aweme3 != null) {
                                    aid = aweme3.getAid();
                                }
                                if (Intrinsics.areEqual(aid, aweme.getAid())) {
                                    View view2 = c2ItemViewHolder.itemView;
                                    if (view2 != null) {
                                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.cw__res_0x7f0a1738);
                                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                                        int[] iArrLIZ = C569160MDv.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                                        C569170MDw c569170MDw = (C569170MDw) otherEntranceOptComponent.b.getValue();
                                        if (c569170MDw != null && (nextLiveData2 = c569170MDw.a) != null) {
                                            nextLiveData2.setValue(new C0MFC(aweme.getAid(), iArrLIZ));
                                        }
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("继续播卡片位置：");
                                        sb3.append(C569160MDv.LIZIZ(iArrLIZ));
                                        StringBuilderCache.release(sb3);
                                    }
                                    ViewTreeObserver viewTreeObserver3 = recyclerView2.getViewTreeObserver();
                                    if (viewTreeObserver3 != null) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver3, this);
                                    }
                                }
                            }
                        }
                        i++;
                    }
                    if (this.a && (viewTreeObserver2 = recyclerView.getViewTreeObserver()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this);
                    }
                }
            });
        }
    }
}
