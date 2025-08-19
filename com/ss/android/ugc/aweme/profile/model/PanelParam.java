package com.ss.android.ugc.aweme.profile.model;

import android.app.Activity;
import android.view.View;
import android.widget.PopupWindow;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class PanelParam {
    public final Activity activity;
    public final View anchorView;
    public final Aweme aweme;
    public final Function3<PopupWindow, Integer, FavoritesFolderInfo, Unit> callBack;
    public final String enterFrom;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PanelParam)) {
            return false;
        }
        PanelParam panelParam = (PanelParam) obj;
        return Intrinsics.areEqual(this.activity, panelParam.activity) && Intrinsics.areEqual(this.enterFrom, panelParam.enterFrom) && Intrinsics.areEqual(this.aweme, panelParam.aweme) && Intrinsics.areEqual(this.anchorView, panelParam.anchorView) && Intrinsics.areEqual(this.callBack, panelParam.callBack);
    }

    public final int hashCode() {
        int iHashCode = ((this.activity.hashCode() * 31) + this.enterFrom.hashCode()) * 31;
        Aweme aweme = this.aweme;
        int iHashCode2 = (iHashCode + (aweme == null ? 0 : aweme.hashCode())) * 31;
        View view = this.anchorView;
        return ((iHashCode2 + (view != null ? view.hashCode() : 0)) * 31) + this.callBack.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PanelParam(activity=");
        sb.append(this.activity);
        sb.append(", enterFrom=");
        sb.append(this.enterFrom);
        sb.append(", aweme=");
        sb.append(this.aweme);
        sb.append(", anchorView=");
        sb.append(this.anchorView);
        sb.append(", callBack=");
        sb.append(this.callBack);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Activity LIZ() {
        return this.activity;
    }

    public final View LIZIZ() {
        return this.anchorView;
    }

    public final Aweme LIZJ() {
        return this.aweme;
    }

    public final Function3<PopupWindow, Integer, FavoritesFolderInfo, Unit> LIZLLL() {
        return this.callBack;
    }

    public PanelParam(Activity activity, Aweme aweme, View view, Function3 callBack) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.activity = activity;
        this.enterFrom = "";
        this.aweme = aweme;
        this.anchorView = view;
        this.callBack = callBack;
    }
}
