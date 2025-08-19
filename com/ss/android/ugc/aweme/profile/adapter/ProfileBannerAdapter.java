package com.ss.android.ugc.aweme.profile.adapter;

import X.C10V1;
import X.C10V4;
import X.C19297110Us;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ies.uikit.viewpager.AbsPagerAdapter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ProfileBannerAdapter extends AbsPagerAdapter {
    public View a;
    public List<C10V4> b;
    public final ColorDrawable c;
    public C10V1 d;

    public final C10V1 LJJ() {
        C10V1 c10v1 = this.d;
        if (c10v1 != null) {
            return c10v1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("params");
        return null;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        List<C10V4> list = this.b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileBannerAdapter(Context context, LayoutInflater inflater) {
        super(context, inflater);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.c = new ColorDrawable(C19297110Us.LIZ());
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void setPrimaryItem(ViewGroup container, int i, Object object) {
        View view;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        if (object instanceof View) {
            view = (View) object;
        } else {
            view = null;
        }
        this.a = view;
        super.setPrimaryItem(container, i, object);
    }

    public final void LJJI(String str, boolean z, boolean z2) {
        String str2;
        int i;
        String str3;
        if (z) {
            str2 = "profile_image_load_monitor";
        } else {
            str2 = "profile_image_error_monitor";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        int i2 = 0;
        if (LJJ().LIZIZ) {
            i = 1;
        } else {
            i = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_self", i);
        eventMapBuilderNewBuilder.appendParam("type", "banner");
        String str4 = LJJ().LJIIIIZZ;
        if (str4 != null && str4.length() != 0) {
            str3 = LJJ().LJIIIIZZ;
        } else {
            str3 = LJJ().LJI;
        }
        eventMapBuilderNewBuilder.appendParam("page_enter_from", str3);
        String str5 = LJJ().LJII;
        if (str5 == null) {
            str5 = "";
        }
        eventMapBuilderNewBuilder.appendParam("page_enter_method", str5);
        if (LJJ().LIZIZ) {
            if (LJJ().LJIIIZ) {
                i2 = 1;
            }
            eventMapBuilderNewBuilder.appendParam("is_from_home", i2);
        }
        if (z2) {
            eventMapBuilderNewBuilder.appendParam("sub_type", "banner_multi");
        }
        if (!z) {
            if (str == null) {
                str = "";
            }
            eventMapBuilderNewBuilder.appendParam("error_msg", str);
            Context mContext = this.mContext;
            Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
            eventMapBuilderNewBuilder.appendParam("is_no_network", !NetworkUtils.isNetworkAvailable(mContext) ? 1 : 0);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.adapter.ProfileBannerAdapter", "com.ss.android.ugc.aweme.profile.adapter.ProfileBannerAdapter", "mobImageLoadResult", "(ZZLjava/lang/String;)V", "0");
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00f6, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6.LIZIZ, r4.LJ) != false) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0138  */
    @Override // com.bytedance.ies.uikit.viewpager.AbsPagerAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View getView(int r20, android.view.View r21, android.view.ViewGroup r22) {
        /*
            Method dump skipped, instructions count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.adapter.ProfileBannerAdapter.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }
}
