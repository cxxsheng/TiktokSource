package com.ss.android.ugc.aweme.following.recent;

import X.C19460310y6;
import X.C572120MPf;
import X.InterfaceC1659530tB6;
import com.bytedance.dux.toast.DuxToast;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autonext.AutoNextBaseComponent;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes6.dex */
public final class UserChangedToastFeedComponent extends AutoNextBaseComponent {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final C572120MPf l;

    /* renamed from: m, reason: collision with root package name */
    public String f10223m;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "UserChangedToastFeedComponent";
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(UserChangedToastFeedComponent.class, "mFollowingListToastHasShown", "getMFollowingListToastHasShown()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        n = new KProperty[]{mutablePropertyReference1Impl};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserChangedToastFeedComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Boolean defaultValue = Boolean.FALSE;
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        this.l = new C572120MPf(defaultValue);
        this.f10223m = feedContext.getFeedParamP().getUid();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autonext.AutoNextBaseComponent, com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        C572120MPf c572120MPf = this.l;
        KProperty<?>[] kPropertyArr = n;
        if (((Boolean) c572120MPf.getValue(this, kPropertyArr[0])).booleanValue()) {
            return;
        }
        super.onPageSelected(i);
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null) {
            if (Intrinsics.areEqual(this.k, "UP")) {
                this.f10223m = currentAweme.getAuthorUid();
                return;
            }
            if (!Intrinsics.areEqual(this.f10223m, currentAweme.getAuthorUid())) {
                this.f10223m = currentAweme.getAuthorUid();
                DuxToast.showText(LJJLIIJ(), "即将播放下一个人的作品");
                this.l.setValue(this, kPropertyArr[0], Boolean.TRUE);
                Map<Integer, String> map = C19460310y6.LIZ;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("guide_type", "next_author");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("following_guide_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "mobFollowingGuideShow", "(Ljava/lang/String;)V", "0");
            }
        }
    }
}
