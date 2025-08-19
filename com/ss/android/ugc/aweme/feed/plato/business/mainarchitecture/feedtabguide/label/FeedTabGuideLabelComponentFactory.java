package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.label;

import X.C14FR;
import X.C14FV;
import X.C1AS2;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.tag.CommonFeedTagManager;
import com.ss.android.ugc.aweme.feed.tag.component.ICommonTagBusinessComponentFactory;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.LabelCandidate;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedTabGuideLabelComponentFactory implements ICommonTagBusinessComponentFactory {
    public static volatile FeedTabGuideLabelComponentFactory LIZ;

    public static FeedTabGuideLabelComponentFactory LIZLLL() {
        if (LIZ == null) {
            synchronized (FeedTabGuideLabelComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new FeedTabGuideLabelComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.tag.component.ICommonTagBusinessComponentFactory
    public final String LIZ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.tag.component.ICommonTagBusinessComponentFactory
    public final String LIZJ() {
        return "hp_tab_guide";
    }

    @Override // com.ss.android.ugc.aweme.feed.tag.component.ICommonTagBusinessComponentFactory
    public final C14FR LIZIZ() {
        C1AS2.LIZIZ.LIZLLL("FeedTabGuideLabelComponentFactory", "getBusinessComponent");
        return new C14FV() { // from class: X.14Ei
            @Override // X.C14FR
            public final void LJI(CommonFeedTagManager ability, LabelCandidate labelCandidate) {
                Intrinsics.checkNotNullParameter(ability, "ability");
                Intrinsics.checkNotNullParameter(labelCandidate, "labelCandidate");
                super.LJI(ability, labelCandidate);
                C1AS2 c1as2 = C1AS2.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onShow data ");
                sb.append(labelCandidate);
                c1as2.LIZLLL("FeedTabGuideLabelComponent", StringBuilderCache.release(sb));
                FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.14ES
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C14EO c14eoLIZ = C14EJ.LIZ();
                        if (c14eoLIZ != null) {
                            c14eoLIZ.b.setValue(null);
                        }
                    }
                });
            }

            /* JADX WARN: Removed duplicated region for block: B:40:0x0070  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static java.util.Map LJIILL(X.C14FQ r5, com.ss.ugc.aweme.LabelCandidate r6) {
                /*
                    com.ss.ugc.aweme.StaticLabelInfo r0 = r6.staticLabel
                    r4 = 0
                    if (r0 == 0) goto L70
                    java.util.List<com.ss.ugc.aweme.LabelDataMap> r0 = r0.dataMap
                    if (r0 == 0) goto L70
                    java.util.Iterator r3 = r0.iterator()
                Ld:
                    boolean r0 = r3.hasNext()
                    if (r0 == 0) goto L6e
                    java.lang.Object r2 = r3.next()
                    r0 = r2
                    com.ss.ugc.aweme.LabelDataMap r0 = (com.ss.ugc.aweme.LabelDataMap) r0
                    java.lang.String r1 = r0.key
                    java.lang.String r0 = "default_data"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto Ld
                L24:
                    com.ss.ugc.aweme.LabelDataMap r2 = (com.ss.ugc.aweme.LabelDataMap) r2
                    if (r2 == 0) goto L70
                    com.ss.ugc.aweme.LabelData r0 = r2.data
                    if (r0 == 0) goto L70
                    com.ss.ugc.aweme.TabGuideLabelInfo r0 = r0.tabGuideInfo
                    if (r0 == 0) goto L70
                    java.lang.String r3 = r0.targetTabId
                L32:
                    com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r5.LIZIZ()
                    if (r0 == 0) goto L54
                    com.ss.android.ugc.aweme.feed.model.Aweme r1 = r0.getAweme()
                    if (r1 == 0) goto L54
                    com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r5.LIZIZ()
                    if (r0 == 0) goto L6c
                    java.lang.String r0 = r0.getEventType()
                L48:
                    com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.model.AwemeFeedTabGuideModel r0 = X.C20273814Ej.LIZ(r1, r0)
                    if (r0 == 0) goto L54
                    X.14En r0 = r0.LIZJ
                    if (r0 == 0) goto L54
                    java.lang.String r4 = r0.LIZ
                L54:
                    java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
                    r2.<init>()
                    java.lang.String r1 = ""
                    if (r4 != 0) goto L5e
                    r4 = r1
                L5e:
                    java.lang.String r0 = "hp_trace_id"
                    r2.put(r0, r4)
                    if (r3 != 0) goto L66
                    r3 = r1
                L66:
                    java.lang.String r0 = "hp_trans_tab"
                    r2.put(r0, r3)
                    return r2
                L6c:
                    r0 = r4
                    goto L48
                L6e:
                    r2 = r4
                    goto L24
                L70:
                    r3 = r4
                    goto L32
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20273714Ei.LJIILL(X.14FQ, com.ss.ugc.aweme.LabelCandidate):java.util.Map");
            }

            /* JADX WARN: Removed duplicated region for block: B:39:0x009e  */
            @Override // X.C14FR
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJFF(com.ss.android.ugc.aweme.feed.tag.CommonFeedTagManager r8, com.ss.ugc.aweme.LabelCandidate r9) {
                /*
                    r7 = this;
                    java.lang.String r0 = "ability"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    java.lang.String r0 = "labelCandidate"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    super.LJFF(r8, r9)
                    com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r8.LIZIZ()
                    r5 = 0
                    if (r0 == 0) goto L24
                    com.ss.android.ugc.aweme.feed.model.Aweme r6 = r0.getAweme()
                L18:
                    java.lang.String r4 = "FeedTabGuideLabelComponent"
                    if (r6 != 0) goto L26
                    X.1AS2 r1 = X.C1AS2.LIZIZ
                    java.lang.String r0 = "onPageSelected aweme == null"
                    r1.LIZLLL(r4, r0)
                    return
                L24:
                    r6 = r5
                    goto L18
                L26:
                    com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r8.LIZIZ()
                    if (r0 == 0) goto La0
                    java.lang.String r0 = r0.getEventType()
                L30:
                    com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.model.AwemeFeedTabGuideModel r0 = X.C20273814Ej.LIZ(r6, r0)
                    if (r0 == 0) goto La2
                    X.14En r0 = r0.LIZJ
                    if (r0 == 0) goto La2
                    com.ss.ugc.aweme.StaticLabelInfo r0 = r9.staticLabel
                    if (r0 == 0) goto L9e
                    java.util.List<com.ss.ugc.aweme.LabelDataMap> r0 = r0.dataMap
                    if (r0 == 0) goto L9e
                    java.util.Iterator r3 = r0.iterator()
                L46:
                    boolean r0 = r3.hasNext()
                    if (r0 == 0) goto L9c
                    java.lang.Object r2 = r3.next()
                    r0 = r2
                    com.ss.ugc.aweme.LabelDataMap r0 = (com.ss.ugc.aweme.LabelDataMap) r0
                    java.lang.String r1 = r0.key
                    java.lang.String r0 = "default_data"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto L46
                L5d:
                    com.ss.ugc.aweme.LabelDataMap r2 = (com.ss.ugc.aweme.LabelDataMap) r2
                    if (r2 == 0) goto L9e
                    com.ss.ugc.aweme.LabelData r0 = r2.data
                    if (r0 == 0) goto L9e
                    com.ss.ugc.aweme.TabGuideLabelInfo r0 = r0.tabGuideInfo
                    if (r0 == 0) goto L9e
                    java.lang.String r2 = r0.targetTabId
                L6b:
                    X.0ckA r3 = new X.0ckA
                    java.lang.String r1 = r6.getAid()
                    com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r8.LIZIZ()
                    if (r0 == 0) goto L7b
                    java.lang.String r5 = r0.getEventType()
                L7b:
                    r3.<init>(r1, r5, r2)
                    X.1AS2 r2 = X.C1AS2.LIZIZ
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "onShow data "
                    r1.append(r0)
                    r1.append(r3)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    r2.LIZLLL(r4, r0)
                    X.14ER r0 = new X.14ER
                    r0.<init>()
                    com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt.LIZIZ(r0)
                    return
                L9c:
                    r2 = r5
                    goto L5d
                L9e:
                    r2 = r5
                    goto L6b
                La0:
                    r0 = r5
                    goto L30
                La2:
                    X.1AS2 r1 = X.C1AS2.LIZIZ
                    java.lang.String r0 = "onPageSelected tabGuideLabelModel == null"
                    r1.LIZLLL(r4, r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20273714Ei.LJFF(com.ss.android.ugc.aweme.feed.tag.CommonFeedTagManager, com.ss.ugc.aweme.LabelCandidate):void");
            }

            /* JADX WARN: Removed duplicated region for block: B:34:0x0092  */
            @Override // X.C14FV
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.Map<java.lang.String, java.lang.String> LJIILIIL(X.C14FQ r8, com.ss.ugc.aweme.LabelCandidate r9) {
                /*
                    r7 = this;
                    java.lang.String r0 = "ability"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    java.lang.String r0 = "labelCandidate"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    com.ss.ugc.aweme.StaticLabelInfo r0 = r9.staticLabel
                    r5 = 0
                    if (r0 == 0) goto L92
                    java.util.List<com.ss.ugc.aweme.LabelDataMap> r0 = r0.dataMap
                    if (r0 == 0) goto L92
                    java.util.Iterator r3 = r0.iterator()
                L17:
                    boolean r0 = r3.hasNext()
                    if (r0 == 0) goto L90
                    java.lang.Object r2 = r3.next()
                    r0 = r2
                    com.ss.ugc.aweme.LabelDataMap r0 = (com.ss.ugc.aweme.LabelDataMap) r0
                    java.lang.String r1 = r0.key
                    java.lang.String r0 = "default_data"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto L17
                L2e:
                    com.ss.ugc.aweme.LabelDataMap r2 = (com.ss.ugc.aweme.LabelDataMap) r2
                    if (r2 == 0) goto L92
                    com.ss.ugc.aweme.LabelData r0 = r2.data
                    if (r0 == 0) goto L92
                    com.ss.ugc.aweme.TabGuideLabelInfo r0 = r0.tabGuideInfo
                    if (r0 == 0) goto L92
                    java.lang.String r6 = r0.targetTabId
                L3c:
                    r8.LIZIZ()
                    com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r8.LIZIZ()
                    if (r0 == 0) goto L4f
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
                    if (r0 == 0) goto L4f
                    java.lang.String r5 = r0.getAid()
                L4f:
                    java.util.Map r4 = LJIILL(r8, r9)
                    java.util.ArrayList r1 = new java.util.ArrayList
                    r1.<init>()
                    java.util.List<X.0tk4> r0 = X.C1681220tk5.LIZIZ
                    r1.addAll(r0)
                    java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
                    r3.<init>()
                    java.util.Iterator r2 = r1.iterator()
                L66:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L94
                    java.lang.Object r1 = r2.next()
                    X.0tk4 r1 = (X.InterfaceC1681210tk4) r1
                    java.lang.String r0 = r1.LIZ()
                    if (r0 == 0) goto L66
                    int r0 = r0.length()
                    if (r0 == 0) goto L66
                    java.lang.String r0 = r1.LIZ()
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
                    if (r0 == 0) goto L66
                    java.util.Map r0 = r1.LIZIZ()
                    r3.putAll(r0)
                    goto L66
                L90:
                    r2 = r5
                    goto L2e
                L92:
                    r6 = r5
                    goto L3c
                L94:
                    r4.putAll(r3)
                    X.1AS2 r2 = X.C1AS2.LIZIZ
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "provideClickTrackParams aid "
                    r1.append(r0)
                    r1.append(r5)
                    java.lang.String r0 = ", params "
                    r1.append(r0)
                    r1.append(r4)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.String r0 = "FeedTabGuideLabelComponent"
                    r2.LIZLLL(r0, r1)
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20273714Ei.LJIILIIL(X.14FQ, com.ss.ugc.aweme.LabelCandidate):java.util.Map");
            }

            /* JADX WARN: Removed duplicated region for block: B:46:0x00bd  */
            @Override // X.C14FV
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.Map LJIILJJIL(com.ss.android.ugc.aweme.feed.tag.CommonFeedTagManager r8, com.ss.ugc.aweme.LabelCandidate r9) {
                /*
                    r7 = this;
                    java.lang.String r0 = "ability"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    java.lang.String r0 = "labelCandidate"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    com.ss.ugc.aweme.StaticLabelInfo r0 = r9.staticLabel
                    r5 = 0
                    if (r0 == 0) goto Lbd
                    java.util.List<com.ss.ugc.aweme.LabelDataMap> r0 = r0.dataMap
                    if (r0 == 0) goto Lbd
                    java.util.Iterator r3 = r0.iterator()
                L17:
                    boolean r0 = r3.hasNext()
                    if (r0 == 0) goto Lba
                    java.lang.Object r2 = r3.next()
                    r0 = r2
                    com.ss.ugc.aweme.LabelDataMap r0 = (com.ss.ugc.aweme.LabelDataMap) r0
                    java.lang.String r1 = r0.key
                    java.lang.String r0 = "default_data"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto L17
                L2e:
                    com.ss.ugc.aweme.LabelDataMap r2 = (com.ss.ugc.aweme.LabelDataMap) r2
                    if (r2 == 0) goto Lbd
                    com.ss.ugc.aweme.LabelData r0 = r2.data
                    if (r0 == 0) goto Lbd
                    com.ss.ugc.aweme.TabGuideLabelInfo r0 = r0.tabGuideInfo
                    if (r0 == 0) goto Lbd
                    java.lang.String r6 = r0.targetTabId
                L3c:
                    r8.LIZIZ()
                    com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r8.LIZIZ()
                    if (r0 == 0) goto L4f
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
                    if (r0 == 0) goto L4f
                    java.lang.String r5 = r0.getAid()
                L4f:
                    java.util.Map r3 = LJIILL(r8, r9)
                    com.ss.ugc.aweme.StaticLabelInfo r0 = r9.staticLabel
                    if (r0 == 0) goto Lb7
                    java.util.List<com.ss.ugc.aweme.LabelAction> r0 = r0.actions
                    if (r0 == 0) goto Lb7
                    java.util.Iterator r4 = r0.iterator()
                L5f:
                    boolean r0 = r4.hasNext()
                    if (r0 == 0) goto Lb7
                    java.lang.Object r2 = r4.next()
                    r0 = r2
                    com.ss.ugc.aweme.LabelAction r0 = (com.ss.ugc.aweme.LabelAction) r0
                    int r1 = r0.actionType
                    r0 = 5
                    if (r1 != r0) goto L5f
                    if (r2 == 0) goto Lb7
                    java.lang.String r1 = "1"
                L75:
                    java.lang.String r0 = "if_can_click"
                    r3.put(r0, r1)
                    java.util.ArrayList r1 = new java.util.ArrayList
                    r1.<init>()
                    java.util.List<X.0tk4> r0 = X.C1681220tk5.LIZIZ
                    r1.addAll(r0)
                    java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
                    r4.<init>()
                    java.util.Iterator r2 = r1.iterator()
                L8d:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto Lc0
                    java.lang.Object r1 = r2.next()
                    X.0tk4 r1 = (X.InterfaceC1681210tk4) r1
                    java.lang.String r0 = r1.LIZ()
                    if (r0 == 0) goto L8d
                    int r0 = r0.length()
                    if (r0 == 0) goto L8d
                    java.lang.String r0 = r1.LIZ()
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
                    if (r0 == 0) goto L8d
                    java.util.Map r0 = r1.LJ()
                    r4.putAll(r0)
                    goto L8d
                Lb7:
                    java.lang.String r1 = "0"
                    goto L75
                Lba:
                    r2 = r5
                    goto L2e
                Lbd:
                    r6 = r5
                    goto L3c
                Lc0:
                    r3.putAll(r4)
                    X.1AS2 r2 = X.C1AS2.LIZIZ
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "provideShowTrackParams aid "
                    r1.append(r0)
                    r1.append(r5)
                    java.lang.String r0 = ", params "
                    r1.append(r0)
                    r1.append(r3)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.String r0 = "FeedTabGuideLabelComponent"
                    r2.LIZLLL(r0, r1)
                    return r3
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20273714Ei.LJIILJJIL(com.ss.android.ugc.aweme.feed.tag.CommonFeedTagManager, com.ss.ugc.aweme.LabelCandidate):java.util.Map");
            }

            /* JADX WARN: Removed duplicated region for block: B:64:0x010d  */
            @Override // X.C14FV, X.C14FR
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJII(com.ss.android.ugc.aweme.feed.tag.CommonFeedTagManager r10, com.ss.ugc.aweme.LabelCandidate r11) {
                /*
                    Method dump skipped, instructions count: 286
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20273714Ei.LJII(com.ss.android.ugc.aweme.feed.tag.CommonFeedTagManager, com.ss.ugc.aweme.LabelCandidate):void");
            }

            /* JADX WARN: Removed duplicated region for block: B:21:0x0046  */
            @Override // X.C14FV, X.C14FR
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final com.ss.android.ugc.aweme.feed.tag.template.element.TemplateTagView LJIIJ(com.ss.android.ugc.aweme.feed.tag.CommonFeedTagManager r14, com.ss.ugc.aweme.LabelCandidate r15) {
                /*
                    Method dump skipped, instructions count: 270
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20273714Ei.LJIIJ(com.ss.android.ugc.aweme.feed.tag.CommonFeedTagManager, com.ss.ugc.aweme.LabelCandidate):com.ss.android.ugc.aweme.feed.tag.template.element.TemplateTagView");
            }

            /* JADX WARN: Removed duplicated region for block: B:31:0x0091  */
            @Override // X.C14FV, X.C14FR
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LJIIL(com.ss.android.ugc.aweme.feed.model.Aweme r9, java.lang.String r10, com.ss.ugc.aweme.LabelCandidate r11) {
                /*
                    Method dump skipped, instructions count: 352
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20273714Ei.LJIIL(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, com.ss.ugc.aweme.LabelCandidate):boolean");
            }
        };
    }
}
