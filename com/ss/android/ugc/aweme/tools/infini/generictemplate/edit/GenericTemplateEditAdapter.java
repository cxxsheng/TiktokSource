package com.ss.android.ugc.aweme.tools.infini.generictemplate.edit;

import X.C02ZB;
import X.C0QSM;
import X.C0QSP;
import X.C0QSY;
import X.C0QWI;
import X.C0QWJ;
import X.C0QWK;
import X.C0QWL;
import X.C0QWY;
import Y.ACListenerS9S0201000_16;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS429S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class GenericTemplateEditAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final boolean a;
    public final Function2<C0QSP, Integer, Unit> b;
    public final List<C0QSP> c;
    public boolean d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    public final void LLLLJI() {
        if (!this.a) {
            return;
        }
        Iterator it = ((ArrayList) this.c).iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C0QSP c0qsp = (C0QSP) next;
            if (c0qsp.getPlayState()) {
                c0qsp.LJFF(false);
                notifyItemChanged(i, new C0QSM(false));
            }
            i = i2;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        C0QSY c0qsy;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        if ((holder instanceof C0QSY) && (c0qsy = (C0QSY) holder) != null) {
            c0qsy.g.LIZ();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        LLLLIL(holder, i, true);
    }

    public final class TemplateEditDragHandler extends C0QWI {
        public final Function4<List<? extends C0QSP>, Boolean, Integer, Integer, Unit> LIZ;
        public final Function2<RecyclerView, RecyclerView.ViewHolder, Boolean> LIZIZ;
        public final LifecycleOwner LIZJ;
        public final /* synthetic */ GenericTemplateEditAdapter LIZLLL;

        @Override // X.C0QWI
        public final boolean LIZIZ(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            Function2<RecyclerView, RecyclerView.ViewHolder, Boolean> function2 = this.LIZIZ;
            if (function2 != null) {
                return function2.invoke(recyclerView, viewHolder).booleanValue();
            }
            super.LIZIZ(recyclerView, viewHolder);
            return true;
        }

        @Override // X.C0QWI
        public final void LIZLLL(int i, int i2) {
            C02ZB.LIZ(i, i2, this.LIZLLL.c, AFLambdaS429S0000000_16.get$arr$(30), AFLambdaS429S0000000_16.get$arr$(31));
        }

        @Override // X.C0QWI
        public final C0QWK LJ(int i, int i2) {
            Object orNull = CollectionsKt___CollectionsKt.getOrNull(this.LIZLLL.c, i);
            Object orNull2 = CollectionsKt___CollectionsKt.getOrNull(this.LIZLLL.c, i2);
            if (orNull != null && orNull2 != null) {
                LIZLLL(i, i2);
                return C0QWL.LIZ;
            }
            return C0QWJ.LIZ;
        }

        @Override // X.C0QWI
        public final void LIZJ(int i, int i2, boolean z) {
            Function4<List<? extends C0QSP>, Boolean, Integer, Integer, Unit> function4 = this.LIZ;
            if (function4 != null) {
                function4.invoke(this.LIZLLL.c, Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2));
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:49:0x002a, code lost:
        
            if (r1 != r5) goto L11;
         */
        /* JADX WARN: Removed duplicated region for block: B:13:0x002e A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0041  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x00ea A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:43:0x00ed  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x00f1  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x003f -> B:42:0x00eb). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0080 -> B:42:0x00eb). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x008a -> B:42:0x00eb). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0096 -> B:42:0x00eb). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00a0 -> B:42:0x00eb). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00aa -> B:42:0x00eb). Please report as a decompilation issue!!! */
        @Override // X.C0QWI
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object LIZ(int r11, int r12, kotlin.coroutines.Continuation<? super X.C0QWA> r13) {
            /*
                Method dump skipped, instructions count: 262
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.generictemplate.edit.GenericTemplateEditAdapter.TemplateEditDragHandler.LIZ(int, int, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public TemplateEditDragHandler(GenericTemplateEditAdapter genericTemplateEditAdapter, Function4<? super List<? extends C0QSP>, ? super Boolean, ? super Integer, ? super Integer, Unit> function4, Function2<? super RecyclerView, ? super RecyclerView.ViewHolder, Boolean> function2, LifecycleOwner lifecycleOwner) {
            Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            this.LIZLLL = genericTemplateEditAdapter;
            this.LIZ = function4;
            this.LIZIZ = function2;
            this.LIZJ = lifecycleOwner;
        }
    }

    public GenericTemplateEditAdapter(Function2 onClickItemAction, boolean z) {
        Intrinsics.checkNotNullParameter(onClickItemAction, "onClickItemAction");
        this.a = z;
        this.b = onClickItemAction;
        this.c = new ArrayList();
        this.d = true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1e09, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C0QSY(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i);
            return;
        }
        for (Object obj : payloads) {
            if (obj instanceof C0QSM) {
                LLLLIL(holder, i, ((C0QSM) obj).LIZ);
            } else if (obj instanceof C0QWY) {
                LLLLIL(holder, i, true);
            }
        }
    }

    public final void LLLLIL(RecyclerView.ViewHolder viewHolder, int i, boolean z) {
        C0QSY c0qsy;
        C0QSP c0qsp = (C0QSP) CollectionsKt___CollectionsKt.getOrNull(this.c, i);
        if (c0qsp != null) {
            if ((viewHolder instanceof C0QSY) && (c0qsy = (C0QSY) viewHolder) != null) {
                TextView textView = c0qsy.d;
                StringBuilder sb = StringBuilderCache.get();
                String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(c0qsp.getDuration() / 1000)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                sb.append(str);
                sb.append((char) 31186);
                textView.setText(StringBuilderCache.release(sb));
                if (c0qsp.LIZIZ()) {
                    c0qsy.e.setVisibility(0);
                    c0qsy.d.setVisibility(0);
                    c0qsy.g.setVisibility(8);
                    c0qsy.g.LIZ();
                } else {
                    c0qsy.e.setVisibility(8);
                    if (c0qsp.getPlayState()) {
                        c0qsy.d.setVisibility(8);
                        c0qsy.g.setVisibility(0);
                        SlotPlayingAnimationView slotPlayingAnimationView = c0qsy.g;
                        slotPlayingAnimationView.i.start();
                        slotPlayingAnimationView.j.start();
                        slotPlayingAnimationView.k.start();
                    } else {
                        c0qsy.d.setVisibility(0);
                        c0qsy.g.setVisibility(8);
                        c0qsy.g.LIZ();
                    }
                }
                if (z) {
                    String string = FileAdapterUtils.LJII(c0qsp.getCover()).toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    AVFrescoHelper.bindImage(c0qsy.f, string, c0qsy.b, c0qsy.c, Bitmap.Config.RGB_565);
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewHolder.itemView, new ACListenerS9S0201000_16(c0qsp, i, this, 10));
        }
    }
}
