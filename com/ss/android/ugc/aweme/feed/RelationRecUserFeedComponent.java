package com.ss.android.ugc.aweme.feed;

import X.C01B1;
import X.C1023810cdk;
import X.C1690660tzJ;
import X.C18NZ;
import X.C192315105m;
import X.C19336510e8;
import X.C19352310gg;
import X.C19362310iI;
import X.C19377810kn;
import X.InterfaceC1659530tB6;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.arch.core.util.Function;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bigcard.mate.provider.FamiliarFeedMateCardProvider;
import com.ss.android.ugc.aweme.bigcard.mate.provider.FamiliarFeedMateListProvider;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes33.dex */
public final class RelationRecUserFeedComponent extends AbsFeedComponent implements C18NZ {
    public final Set<String> j;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "RelationRecUserFeedComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        EventBusWrapper.unregister(this);
        ComplianceServiceProvider.businessService().removePersonalRecommendStatusListener(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RelationRecUserFeedComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = new LinkedHashSet();
    }

    public final List<Integer> LJL(Function<Aweme, Boolean> function) {
        ArrayList arrayList = new ArrayList();
        if (!this.a.feedViewPagerContext().LIZ()) {
            return arrayList;
        }
        List<Aweme> listV3 = this.a.feedDataContext().v3();
        int size = listV3.size();
        for (int i = 0; i < size; i++) {
            if (function.apply(listV3.get(i)).booleanValue()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        if (!ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            deleteRecUserFeedAndScrollNextFeed(new C19377810kn(1, "", "", getEventType(), ""));
        }
    }

    @Subscribe
    public final void onRecUserFeedAwemeChangeEvent(final C1023810cdk c1023810cdk) {
        if (c1023810cdk != null && TextUtils.equals(c1023810cdk.LIZIZ, "homepage_hot")) {
            ArrayList arrayList = (ArrayList) LJL(new Function() { // from class: X.10kp
                /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
                @Override // androidx.arch.core.util.Function
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object apply(java.lang.Object r4) {
                    /*
                        r3 = this;
                        com.ss.android.ugc.aweme.feed.model.Aweme r4 = (com.ss.android.ugc.aweme.feed.model.Aweme) r4
                        if (r4 == 0) goto L1e
                        com.ss.android.ugc.aweme.service.RelationService r2 = com.ss.android.ugc.aweme.service.RelationService.INSTANCE
                        java.lang.String r1 = r2.getRecUserBigCardAwemeUniqueKey(r4)
                        X.0cdk r0 = r1
                        com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.LIZ
                        java.lang.String r0 = r2.getRecUserBigCardAwemeUniqueKey(r0)
                        boolean r0 = android.text.TextUtils.equals(r1, r0)
                        if (r0 == 0) goto L1e
                        r0 = 1
                    L19:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                        return r0
                    L1e:
                        r0 = 0
                        goto L19
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C19378010kp.apply(java.lang.Object):java.lang.Object");
                }
            });
            if (arrayList.isEmpty()) {
                return;
            }
            int iIntValue = ((Number) arrayList.get(0)).intValue();
            ArrayList arrayList2 = new ArrayList(1);
            arrayList2.add(c1023810cdk.LIZ);
            this.a.feedDataContext().LJIIIZ(iIntValue, iIntValue, "relation", arrayList2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0059  */
    @Override // X.C18NZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLL(boolean r8) {
        /*
            r7 = this;
            com.bytedance.ies.abmock.SettingsManager r2 = com.bytedance.ies.abmock.SettingsManager.getInstance()
            java.lang.String r1 = "degradation_delete_un_follow_familiar_video_switch"
            r0 = 1
            boolean r0 = r2.getBooleanValue(r1, r0)
            if (r0 == 0) goto L76
            if (r8 != 0) goto L76
            X.0tB6 r0 = r7.a
            com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext r0 = r0.feedDataContext()
            java.util.List r3 = r0.v3()
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L76
            int r0 = r3.size()
            int r5 = r0 + (-1)
            if (r5 < 0) goto L76
        L27:
            int r6 = r5 + (-1)
            java.lang.Object r4 = r3.get(r5)
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = (com.ss.android.ugc.aweme.feed.model.Aweme) r4
            java.lang.String r1 = r7.getEventType()
            com.ss.android.ugc.aweme.service.RelationService r0 = com.ss.android.ugc.aweme.service.RelationService.INSTANCE
            boolean r0 = r0.isUnFollowFamiliarVideo(r4, r1)
            if (r0 != 0) goto L59
            boolean r0 = X.C1675580taz.LIZ(r4)
            if (r0 != 0) goto L59
            X.10iI r2 = X.C19362310iI.LIZIZ
            java.lang.String r0 = r7.getEventType()
            java.lang.String r1 = "personalRecommendStatusListener change"
            boolean r0 = r2.LJIJJ(r4, r0, r1)
            if (r0 != 0) goto L59
            java.lang.String r0 = r7.getEventType()
            boolean r0 = r2.LJIJJ(r4, r0, r1)
            if (r0 == 0) goto L70
        L59:
            X.0tB6 r0 = r7.a
            com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext r2 = r0.feedDataContext()
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r3, r5)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            if (r0 == 0) goto L74
            java.lang.String r1 = r0.getAid()
        L6b:
            java.lang.String r0 = "none"
            r2.LJIIJ(r1, r0)
        L70:
            if (r6 < 0) goto L76
            r5 = r6
            goto L27
        L74:
            r1 = 0
            goto L6b
        L76:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.RelationRecUserFeedComponent.LJJLL(boolean):void");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void deleteContactPermissionCardAndScrollNextFeed(C19352310gg c19352310gg) {
        if (this.a.feedViewPagerContext().LIZ() && c19352310gg != null) {
            String eventType = getEventType();
            int i = c19352310gg.LIZ;
            boolean z = true;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2 || Intrinsics.areEqual(eventType, c19352310gg.LIZIZ)) {
                        return;
                    }
                } else if (!Intrinsics.areEqual(eventType, c19352310gg.LIZIZ)) {
                    return;
                }
            }
            List<Aweme> listV3 = this.a.feedDataContext().v3();
            int currentPosition = this.a.feedDataContext().getCurrentPosition();
            if (currentPosition >= 0 && currentPosition < listV3.size()) {
                List<Integer> listLJL = LJL(new Function() { // from class: X.10kr
                    @Override // androidx.arch.core.util.Function
                    public final Object apply(Object obj) {
                        return Boolean.valueOf(C19343610fH.LIZIZ.LJIIJ((Aweme) obj));
                    }
                });
                RelationService relationService = RelationService.INSTANCE;
                if (!relationService.getRelationUtils().LJIIJ(getEventType()) && !relationService.getRelationUtils().LJIIJJI(getEventType())) {
                    z = false;
                }
                ArrayList arrayList = (ArrayList) listLJL;
                int size = arrayList.size() - 1;
                if (size < 0) {
                    return;
                }
                while (true) {
                    int i2 = size - 1;
                    int iIntValue = ((Number) arrayList.get(size)).intValue();
                    if (!c19352310gg.LIZJ || currentPosition != iIntValue || !z) {
                        LJJZ(iIntValue, null);
                    }
                    if (i2 >= 0) {
                        size = i2;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        Aweme aweme;
        String aid;
        super.onPageSelected(i);
        if (Intrinsics.areEqual(this.a.getFeedParamP().getEventType(), "homepage_familiar") && (aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(this.a.feedDataContext().v3(), i + 2)) != null && (aid = aweme.getAid()) != null && aid.length() > 0 && C19362310iI.LIZIZ.LJIL(aweme) && this.j.add(aid)) {
            if (((aweme.getAwemeType() == 4020 || (C01B1.LIZ() && aweme.getAwemeType() == 4000)) && !FamiliarFeedMateCardProvider.LIZ.LJFF(false)) || (aweme.getAwemeType() == 4021 && !FamiliarFeedMateListProvider.LIZ.LJFF(false))) {
                this.a.feedDataContext().LJIIJ(aid, "none");
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void deleteRecUserFeedAndScrollNextFeed(final C19377810kn event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.a.feedViewPagerContext().LIZ()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deleteRecUserFeedAndScrollNextFeed: event=");
        sb.append(event);
        C192315105m.LIZLLL(StringBuilderCache.release(sb));
        int i = event.LIZ;
        int i2 = -1;
        if (i == 1) {
            ArrayList arrayList = (ArrayList) LJL(new Function() { // from class: X.10ks
                @Override // androidx.arch.core.util.Function
                public final Object apply(Object obj) {
                    return Boolean.valueOf(RelationService.INSTANCE.isRecUserBigCard((Aweme) obj));
                }
            });
            int size = arrayList.size() - 1;
            if (size >= 0) {
                while (true) {
                    int i3 = size - 1;
                    LJJZ(((Number) arrayList.get(size)).intValue(), event.LIZJ);
                    if (i3 < 0) {
                        break;
                    } else {
                        size = i3;
                    }
                }
            }
            RelationService.INSTANCE.recUserBigCardService().LIZ();
            C19336510e8.LIZ.LIZIZ();
            return;
        }
        if (i == 0) {
            Iterator<Aweme> it = this.a.feedDataContext().v3().iterator();
            while (it.hasNext() && !Intrinsics.areEqual(it.next().getAid(), event.LIZIZ)) {
            }
            String str = event.LIZIZ;
            Iterator<Aweme> it2 = this.a.feedDataContext().v3().iterator();
            int i4 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                if (Intrinsics.areEqual(it2.next().getAid(), str)) {
                    i2 = i4;
                    break;
                }
                i4++;
            }
            LJJZ(i2, event.LIZJ);
            RelationService.INSTANCE.recUserBigCardService().LIZ();
            C19336510e8.LIZ.LIZ(event.LJ);
            return;
        }
        if (i == 2 && TextUtils.equals(event.LIZLLL, getEventType())) {
            if (!TextUtils.equals(event.LIZLLL, "homepage_hot")) {
                List<Integer> listLJL = LJL(new Function() { // from class: X.10kq
                    @Override // androidx.arch.core.util.Function
                    public final Object apply(Object obj) {
                        boolean z;
                        Aweme item = (Aweme) obj;
                        Intrinsics.checkNotNullParameter(item, "item");
                        if (RelationService.INSTANCE.isRecUserBigCard(item) && item.getAuthor() == null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    }
                });
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("deleteRecUserFeedAndScrollNextFeed: useless rec user index list=");
                sb2.append(listLJL);
                C192315105m.LIZLLL(StringBuilderCache.release(sb2));
                ArrayList arrayList2 = (ArrayList) listLJL;
                int size2 = arrayList2.size() - 1;
                if (size2 < 0) {
                    return;
                }
                while (true) {
                    int i5 = size2 - 1;
                    LJJZ(((Number) arrayList2.get(size2)).intValue(), event.LIZJ);
                    if (i5 >= 0) {
                        size2 = i5;
                    } else {
                        return;
                    }
                }
            }
        } else if (event.LIZ == 3) {
            List<Integer> listLJL2 = LJL(new Function() { // from class: X.10ko
                /* JADX WARN: Removed duplicated region for block: B:13:0x0026  */
                @Override // androidx.arch.core.util.Function
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object apply(java.lang.Object r4) {
                    /*
                        r3 = this;
                        com.ss.android.ugc.aweme.feed.model.Aweme r4 = (com.ss.android.ugc.aweme.feed.model.Aweme) r4
                        if (r4 == 0) goto L26
                        com.ss.android.ugc.aweme.service.RelationService r2 = com.ss.android.ugc.aweme.service.RelationService.INSTANCE
                        boolean r0 = r2.isRecUserBigCard(r4)
                        if (r0 == 0) goto L26
                        com.ss.android.ugc.aweme.profile.model.User r0 = r4.getAuthor()
                        if (r0 != 0) goto L26
                        X.10kn r0 = r1
                        java.lang.String r1 = r0.LJ
                        java.lang.String r0 = r2.getRecUserBigCardAwemeUniqueKey(r4)
                        boolean r0 = android.text.TextUtils.equals(r1, r0)
                        if (r0 == 0) goto L26
                        r0 = 1
                    L21:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                        return r0
                    L26:
                        r0 = 0
                        goto L21
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C19377910ko.apply(java.lang.Object):java.lang.Object");
                }
            });
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("deleteRecUserFeedAndScrollNextFeed: useless rec user index list=");
            sb3.append(listLJL2);
            C192315105m.LIZLLL(StringBuilderCache.release(sb3));
            ArrayList arrayList3 = (ArrayList) listLJL2;
            int size3 = arrayList3.size() - 1;
            if (size3 >= 0) {
                while (true) {
                    int i6 = size3 - 1;
                    LJJZ(((Number) arrayList3.get(size3)).intValue(), event.LIZJ);
                    if (i6 < 0) {
                        break;
                    } else {
                        size3 = i6;
                    }
                }
            }
            RelationService.INSTANCE.recUserBigCardService().LIZ();
            C19336510e8.LIZ.LIZ(event.LJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        EventBusWrapper.register(this);
        ComplianceServiceProvider.businessService().addPersonalRecommendStatusListener(this);
    }

    public final void LJJZ(int i, String str) {
        if (this.a.feedViewPagerContext().LIZ() && i >= 0 && i < this.a.feedDataContext().getItemCount()) {
            List<Aweme> listV3 = this.a.feedDataContext().v3();
            int currentPosition = this.a.feedDataContext().getCurrentPosition();
            if (currentPosition >= 0 && currentPosition < listV3.size()) {
                String aid = null;
                if (i == currentPosition) {
                    int i2 = currentPosition + 1;
                    if (i2 >= 0 && i2 < listV3.size()) {
                        VerticalViewPager verticalViewPagerLJFF = this.a.feedViewPagerContext().LJFF();
                        if ((verticalViewPagerLJFF instanceof VerticalViewPager) && verticalViewPagerLJFF != null) {
                            verticalViewPagerLJFF.LJJIL(i2, true);
                        }
                    }
                    Context contextP = this.a.getContextP();
                    if (!TextUtils.isEmpty(str) && contextP != null) {
                        DmtToast.makeNegativeToast(contextP, str).show();
                    }
                }
                IFeedDataContext iFeedDataContextFeedDataContext = this.a.feedDataContext();
                Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(listV3, i);
                if (aweme != null) {
                    aid = aweme.getAid();
                }
                iFeedDataContextFeedDataContext.LJIIJ(aid, "none");
            }
        }
    }
}
