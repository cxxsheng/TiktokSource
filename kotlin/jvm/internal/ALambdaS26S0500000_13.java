package kotlin.jvm.internal;

import X.C0I35;
import X.C0IFC;
import X.C0M9H;
import X.C0M9X;
import X.InterfaceC568000M9j;
import Y.ACListenerS26S0200000_13;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.creativex.mediaimport.repository.internal.iterablesource.DefaultMaterialItemCombinedIterator;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.ultra.config.NavigationParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.profile.tab.adapter.mixlist.MediaMixListViewHolder;
import com.ss.android.ugc.aweme.profile.ui.ProfileDetailParam;
import com.ss.android.ugc.aweme.profile.viewmodel.MediaMixListState;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public class ALambdaS26S0500000_13 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS26S0500000_13 aLambdaS26S0500000_13, Object obj) {
        NavigationParams.Builder builder = (NavigationParams.Builder) obj;
        Intrinsics.checkNotNullParameter(builder, "<this>");
        List<? extends Aweme> list = (List) aLambdaS26S0500000_13.l4;
        builder.getClass();
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        builder.LIZIZ = list;
        builder.LIZJ(new ALambdaS486S0200000_13((View) aLambdaS26S0500000_13.l2, (Aweme) aLambdaS26S0500000_13.l1, BuildConfig.VERSION_CODE));
        builder.LIZIZ(new ALambdaS486S0200000_13((ProfileDetailParam) aLambdaS26S0500000_13.l3, (Bundle) aLambdaS26S0500000_13.l0, 122));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS26S0500000_13 aLambdaS26S0500000_13, Object obj) {
        int i;
        MediaMixListState state = (MediaMixListState) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        MixStruct mixStruct = (MixStruct) aLambdaS26S0500000_13.l2;
        if (mixStruct.mixType == 2) {
            ((MediaMixListViewHolder) aLambdaS26S0500000_13.l4).j2();
            TextView textView = (TextView) aLambdaS26S0500000_13.l3;
            if (textView != null) {
                textView.setText(((MediaMixListViewHolder) aLambdaS26S0500000_13.l4).itemView.getContext().getString(R.string.__res_0x7f116f93));
            }
            ImageView imageView = (ImageView) aLambdaS26S0500000_13.l1;
            if (imageView != null) {
                imageView.setImageDrawable(ContextCompat.getDrawable(((MediaMixListViewHolder) aLambdaS26S0500000_13.l4).itemView.getContext(), R.drawable.__res_0x7f085040));
            }
            ImageView imageView2 = (ImageView) aLambdaS26S0500000_13.l1;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
            MediaMixListViewHolder mediaMixListViewHolder = (MediaMixListViewHolder) aLambdaS26S0500000_13.l4;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mediaMixListViewHolder.itemView, new ACListenerS26S0200000_13(mediaMixListViewHolder, (MixStruct) aLambdaS26S0500000_13.l2, 78));
            return Unit.INSTANCE;
        }
        TextView textView2 = (TextView) aLambdaS26S0500000_13.l3;
        if (textView2 != null) {
            textView2.setText(mixStruct.mixName);
        }
        ImageView imageView3 = (ImageView) aLambdaS26S0500000_13.l1;
        if (imageView3 != null) {
            Context context = ((MediaMixListViewHolder) aLambdaS26S0500000_13.l4).itemView.getContext();
            if (((MixStruct) aLambdaS26S0500000_13.l2).mixType == 12) {
                i = R.drawable.__res_0x7f085041;
            } else {
                i = R.drawable.__res_0x7f084fbb;
            }
            imageView3.setImageDrawable(ContextCompat.getDrawable(context, i));
        }
        ImageView imageView4 = (ImageView) aLambdaS26S0500000_13.l1;
        if (imageView4 != null) {
            imageView4.setVisibility(0);
        }
        ((MediaMixListViewHolder) aLambdaS26S0500000_13.l4).j2();
        View view = (View) aLambdaS26S0500000_13.l0;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS26S0200000_13((MediaMixListViewHolder) aLambdaS26S0500000_13.l4, (MixStruct) aLambdaS26S0500000_13.l2, 79));
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS26S0500000_13 aLambdaS26S0500000_13, Object obj) {
        Object[] it = (Object[]) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll((List) aLambdaS26S0500000_13.l3);
        ArrayList arrayList2 = new ArrayList();
        int i = ((C0IFC) aLambdaS26S0500000_13.l1).LIZ;
        List list = (List) aLambdaS26S0500000_13.l2;
        int[] iArr = (int[]) aLambdaS26S0500000_13.l0;
        DefaultMaterialItemCombinedIterator defaultMaterialItemCombinedIterator = (DefaultMaterialItemCombinedIterator) aLambdaS26S0500000_13.l4;
        int length = it.length;
        int i2 = 0;
        boolean z = false;
        int i3 = 0;
        while (i2 < length) {
            Object obj2 = it[i2];
            int i4 = i3 + 1;
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Pair<com.bytedance.creativex.mediaimport.repository.api.MaterialCursor, kotlin.collections.List<com.bytedance.creativex.mediaimport.repository.api.IMaterialItem>>");
            Pair pair = (Pair) obj2;
            C0IFC c0ifc = (C0IFC) pair.getFirst();
            List list2 = (List) pair.getSecond();
            C0M9H c0m9h = (C0M9H) list.get(i3);
            int i5 = c0m9h.LIZ;
            if (c0ifc.LIZIZ) {
                if (list2.size() >= iArr[i3]) {
                    arrayList2.add(c0m9h);
                } else {
                    int i6 = c0m9h.LIZIZ;
                    if (i6 < defaultMaterialItemCombinedIterator.e) {
                        arrayList2.add(new C0M9H(c0m9h.LIZ, i6 + 1));
                    }
                }
            }
            arrayList.addAll(list2);
            C0I35 c0i35LIZIZ = C0M9X.LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AlbumKit, MaterialCombinedIterator combineFetch, position -> ");
            sb.append(i);
            sb.append(", cursor.position -> ");
            sb.append(c0ifc.LIZ);
            sb.append(", list[");
            sb.append(i5);
            sb.append("].position -> ");
            sb.append(((C0IFC) ((AtomicReference) ((ArrayList) defaultMaterialItemCombinedIterator.f).get(i5)).get()).LIZ);
            sb.append(", cursor.hasNext -> ");
            sb.append(c0ifc.LIZIZ);
            c0i35LIZIZ.i(StringBuilderCache.release(sb));
            i += c0ifc.LIZ - ((C0IFC) ((AtomicReference) ((ArrayList) defaultMaterialItemCombinedIterator.f).get(i5)).get()).LIZ;
            z |= c0ifc.LIZIZ;
            synchronized (defaultMaterialItemCombinedIterator.h) {
                ((AtomicReference) ((ArrayList) defaultMaterialItemCombinedIterator.f).get(i5)).set(c0ifc);
            }
            i2++;
            i3 = i4;
        }
        return new Triple(new C0IFC(i, z), arrayList, arrayList2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS26S0500000_13(List list, List<? extends Aweme> list2, View view, Aweme aweme, ProfileDetailParam profileDetailParam, Bundle bundle) {
        super(1);
        this.$t = bundle;
        this.l4 = list;
        this.l2 = list2;
        this.l1 = view;
        this.l3 = aweme;
        this.l0 = profileDetailParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS26S0500000_13(MixStruct mixStruct, MediaMixListViewHolder mediaMixListViewHolder, TextView textView, ImageView imageView, View view, int i) {
        super(1);
        this.$t = i;
        this.l2 = mixStruct;
        this.l4 = mediaMixListViewHolder;
        this.l3 = textView;
        this.l1 = imageView;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS26S0500000_13(C0IFC c0ifc, C0IFC c0ifc2, List<? extends InterfaceC568000M9j> list, List<C0M9H> list2, int[] iArr, DefaultMaterialItemCombinedIterator defaultMaterialItemCombinedIterator) {
        super(1);
        this.$t = defaultMaterialItemCombinedIterator;
        this.l1 = c0ifc;
        this.l3 = c0ifc2;
        this.l2 = list;
        this.l0 = list2;
        this.l4 = iArr;
    }
}
