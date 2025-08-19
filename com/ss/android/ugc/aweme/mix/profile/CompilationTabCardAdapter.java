package com.ss.android.ugc.aweme.mix.profile;

import X.AbstractC20209813vh;
import X.C1HGI;
import X.C20210013vj;
import X.C2226908hE;
import X.C23573095k;
import X.C554990Liw;
import X.C555000Lix;
import X.C555040Lj1;
import X.C555070Lj4;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.Video;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CompilationTabCardAdapter extends AbstractC20209813vh<Aweme, RecyclerView.ViewHolder> {
    public final Fragment c;
    public boolean d;
    public final Lazy e;

    @Override // X.AbstractC20209813vh
    public final boolean LLLLJI() {
        return this.d;
    }

    public CompilationTabCardAdapter(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.c = fragment;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 618));
    }

    @Override // X.AbstractC20209813vh, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        Object orNull;
        String aid;
        Aweme aweme;
        List<? extends Object> list = this.b;
        String aid2 = null;
        if (list != null) {
            orNull = CollectionsKt___CollectionsKt.getOrNull(list, i);
        } else {
            orNull = null;
        }
        if ((orNull instanceof Aweme) && (aweme = (Aweme) orNull) != null) {
            aid2 = aweme.getAid();
        }
        Aweme aweme2 = ((C554990Liw) this.e.getValue()).c;
        if (aweme2 == null || (aid = aweme2.getAid()) == null) {
            aid = "null";
        }
        if (Intrinsics.areEqual(aid2, aid)) {
            return 1;
        }
        return super.getItemViewType(i);
    }

    @Override // X.AbstractC20209813vh
    public final boolean LLLLIL(Aweme aweme, Aweme aweme2) {
        Aweme oldItem = aweme;
        Aweme newItem = aweme2;
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return Intrinsics.areEqual(oldItem.getAid(), newItem.getAid());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Object orNull;
        C555040Lj1 c555040Lj1;
        Object orNull2;
        Aweme aweme;
        MixStruct mixInfo;
        C555000Lix c555000Lix;
        long diggCount;
        UrlModel cover;
        MixStatisStruct mixStatisStruct;
        String string;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<? extends Object> list = this.b;
        String str = null;
        if (list != null) {
            orNull = CollectionsKt___CollectionsKt.getOrNull(list, i);
        } else {
            orNull = null;
        }
        if (orNull instanceof Aweme) {
            if ((holder instanceof C555000Lix) && (c555000Lix = (C555000Lix) holder) != null) {
                Aweme aweme2 = (Aweme) orNull;
                Intrinsics.checkNotNullParameter(aweme2, "aweme");
                if (c555000Lix.a.isAdded()) {
                    MixStruct mixInfo2 = aweme2.getMixInfo();
                    if (mixInfo2 != null && (mixStatisStruct = mixInfo2.statis) != null && (string = Long.valueOf(mixStatisStruct.currentEpisode).toString()) != null) {
                        c555000Lix.b.setText(c555000Lix.a.getString(R.string.__res_0x7f115d55, string));
                    }
                    Video video = aweme2.getVideo();
                    if (video != null && (cover = video.getCover()) != null) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new C2226908hE(cover.getUri(), cover.getUrlList()));
                        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
                        lightenImageRequestBuilderLoad.intoImageView(c555000Lix.d);
                        lightenImageRequestBuilderLoad.display();
                    }
                    DuxTextView duxTextView = c555000Lix.c;
                    AwemeStatistics statistics = aweme2.getStatistics();
                    if (statistics != null) {
                        diggCount = statistics.getDiggCount();
                    } else {
                        diggCount = 0;
                    }
                    duxTextView.setText(C1HGI.LIZ(diggCount));
                    c555000Lix.e = aweme2;
                    return;
                }
                return;
            }
            return;
        }
        if (!(orNull instanceof C20210013vj) || !(holder instanceof C555040Lj1) || (c555040Lj1 = (C555040Lj1) holder) == null) {
            return;
        }
        String eventType = ((C554990Liw) this.e.getValue()).getEventType();
        List<? extends Object> list2 = this.b;
        if (list2 != null) {
            orNull2 = CollectionsKt___CollectionsKt.getOrNull(list2, 0);
        } else {
            orNull2 = null;
        }
        if ((orNull2 instanceof Aweme) && (aweme = (Aweme) orNull2) != null && (mixInfo = aweme.getMixInfo()) != null) {
            str = mixInfo.mixId;
        }
        c555040Lj1.a = eventType;
        c555040Lj1.b = str;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 0) {
            if (i != 1) {
                int i2 = C555040Lj1.c;
                Context context = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                DuxTextView duxTextView = new DuxTextView(context, null, 0);
                duxTextView.setText(C555070Lj4.LIZIZ(R.string.__res_0x7f115d90));
                duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060187));
                duxTextView.setTextSpec(DuxTextView.TextSpec.P2);
                duxTextView.setGravity(17);
                ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -1);
                marginLayoutParams.leftMargin = C23573095k.LIZLLL(8);
                marginLayoutParams.rightMargin = C23573095k.LIZLLL(18);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, marginLayoutParams);
                duxTextView.setEms(1);
                return new C555040Lj1(duxTextView);
            }
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0a26, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            final Fragment fragment = this.c;
            return new C555000Lix(fragment, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0Liz
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(fragment, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "view");
                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Liy
                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewDetachedFromWindow(View v) {
                            Intrinsics.checkNotNullParameter(v, "v");
                        }

                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewAttachedToWindow(View v) {
                            String str;
                            MixStatisStruct mixStatisStruct;
                            Intrinsics.checkNotNullParameter(v, "v");
                            Aweme aweme = this.a.e;
                            if (aweme == null) {
                                return;
                            }
                            EventMapBuilder eventMapBuilder = new EventMapBuilder();
                            eventMapBuilder.appendParam("enter_from", ((C554990Liw) this.a.f.getValue()).getEventType());
                            eventMapBuilder.appendParam("tab_name", C1698930uCe.LIZIZ.LIZ(23));
                            eventMapBuilder.appendParam("group_id", aweme.getAid());
                            eventMapBuilder.appendParam("to_user_id", aweme.getAuthorUid());
                            MixStruct mixInfo = aweme.getMixInfo();
                            Long lValueOf = null;
                            if (mixInfo != null) {
                                str = mixInfo.mixId;
                            } else {
                                str = null;
                            }
                            eventMapBuilder.appendParam("compilation_id", str);
                            MixStruct mixInfo2 = aweme.getMixInfo();
                            if (mixInfo2 != null && (mixStatisStruct = mixInfo2.statis) != null) {
                                lValueOf = Long.valueOf(mixStatisStruct.currentEpisode);
                            }
                            eventMapBuilder.appendParam("compilation_group_index", lValueOf);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("play_history_mask_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.mix.profile.CompilationTabWatchedVideoVH", "com.ss.android.ugc.aweme.mix.profile.CompilationTabWatchedVideoVH$1", "onViewAttachedToWindow", "(Landroid/view/View;)V", "0");
                        }
                    });
                }
            };
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0a25, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
        return new C555000Lix(this.c, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
    }
}
