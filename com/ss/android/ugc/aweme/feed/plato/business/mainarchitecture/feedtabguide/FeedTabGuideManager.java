package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide;

import X.C1027790ckA;
import X.C1217490hg8;
import X.C14E1;
import X.C14EE;
import X.C14EF;
import X.C14EG;
import X.C14EH;
import X.C1681220tk5;
import X.C1791110wbK;
import X.C1AS2;
import X.C1BQP;
import X.InterfaceC1146810fq8;
import X.InterfaceC530380KkL;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.homepage.feedtabguide.exp.FeedTabGuideConfigExperiment;
import com.ss.android.ugc.aweme.homepage.land.router.HomePageTouteBundleKey;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.ugc.aweme.LabelData;
import com.ss.ugc.aweme.TabGuideLabelInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS263S0300000_40;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes36.dex */
public final class FeedTabGuideManager {
    public static final FeedTabGuideManager LIZ = new FeedTabGuideManager();
    public static final CoroutineScope LIZIZ = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()).plus(new C1791110wbK(CoroutineExceptionHandler.Key)));
    public static final List<InterfaceC530380KkL> LIZJ = new ArrayList();
    public static final C14EG LIZLLL = new C14EG();
    public static final List<C14EH> LJ = new ArrayList();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class GuideType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ GuideType[] $VALUES;
        public static final GuideType BUTTON;
        public static final GuideType LABEL;

        public static EnumEntries<GuideType> getEntries() {
            return $ENTRIES;
        }

        public static GuideType[] values() {
            return (GuideType[]) $VALUES.clone();
        }

        static {
            GuideType guideType = new GuideType("BUTTON", 0);
            BUTTON = guideType;
            GuideType guideType2 = new GuideType("LABEL", 1);
            LABEL = guideType2;
            GuideType[] guideTypeArr = {guideType, guideType2};
            $VALUES = guideTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(guideTypeArr);
        }

        public static GuideType valueOf(String str) {
            return (GuideType) Enum.valueOf(GuideType.class, str);
        }

        public GuideType(String str, int i) {
        }
    }

    public static void LIZJ(C1217490hg8 message) {
        Intrinsics.checkNotNullParameter(message, "message");
        C1AS2 c1as2 = C1AS2.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFeedGuideButtonShowMessage message ");
        sb.append(message);
        c1as2.LIZLLL("FeedTabGuideManager", StringBuilderCache.release(sb));
        BuildersKt__Builders_commonKt.async$default(LIZIZ, null, null, new FeedTabGuideManager$onFeedGuideButtonShowMessage$1(message, null), 3, null);
    }

    public static Map LIZIZ(VideoItemParams videoItemParams) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String eventType = videoItemParams.getEventType();
        String str = "";
        if (eventType == null) {
            eventType = "";
        }
        linkedHashMap.put("enter_from", eventType);
        linkedHashMap.put("enter_method", "click_trans_tab");
        String aid = videoItemParams.getAweme().getAid();
        if (aid == null) {
            aid = "";
        }
        linkedHashMap.put("group_id", aid);
        String authorUid = videoItemParams.getAweme().getAuthorUid();
        if (authorUid != null) {
            str = authorUid;
        }
        linkedHashMap.put("author_id", str);
        Integer num = videoItemParams.getAweme().duration;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        linkedHashMap.put("video_play_total_duration", String.valueOf(iIntValue));
        linkedHashMap.put("video_play_current_duration", String.valueOf(videoItemParams.mFeedContext.feedPlayerContext().currentPosition(videoItemParams.getAweme())));
        return linkedHashMap;
    }

    public final void LIZLLL(VideoItemParams videoItemParams, LabelData labelData) {
        final TabGuideLabelInfo tabGuideLabelInfo;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        String aid = videoItemParams.getAweme().getAid();
        String eventType = videoItemParams.getEventType();
        final String strCurrentSelectTab = null;
        if (labelData != null) {
            tabGuideLabelInfo = labelData.tabGuideInfo;
        } else {
            tabGuideLabelInfo = null;
        }
        if (tabGuideLabelInfo == null) {
            C1AS2 c1as2 = C1AS2.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onFeedTabGuideLabelClick tabGuideInfoData is null! aid ");
            sb.append(aid);
            sb.append(", eventType ");
            sb.append(eventType);
            sb.append(", labelData ");
            sb.append(labelData);
            c1as2.LIZLLL("FeedTabGuideManager", StringBuilderCache.release(sb));
            return;
        }
        final String str = tabGuideLabelInfo.targetTabId;
        String strRelease = labelData.schema;
        if (str != null && str.length() != 0) {
            if (strRelease == null || strRelease.length() == 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("aweme://land_tab?tabid=");
                sb2.append(str);
                strRelease = StringBuilderCache.release(sb2);
            }
            String strLIZ = LIZ(strRelease, LIZIZ(videoItemParams), true);
            C1027790ckA c1027790ckA = new C1027790ckA(aid, eventType, str);
            C1AS2 c1as22 = C1AS2.LIZIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onFeedTabGuideLabelClick data ");
            sb3.append(c1027790ckA);
            c1as22.LIZLLL("FeedTabGuideManager", StringBuilderCache.release(sb3));
            final FragmentActivity activity = videoItemParams.feedItemFragment.getActivity();
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS871S0100000_40(c1027790ckA, 117));
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                strCurrentSelectTab = topTabAbility.currentSelectTab(true);
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("onFeedTabGuideLabelClick aid ");
            sb4.append(aid);
            sb4.append(", eventType ");
            sb4.append(eventType);
            sb4.append(", originTabId ");
            sb4.append(strCurrentSelectTab);
            sb4.append(", targetTabId ");
            sb4.append(tabGuideLabelInfo.targetTabId);
            sb4.append(", schema ");
            sb4.append(strLIZ);
            c1as22.LIZLLL("FeedTabGuideManager", StringBuilderCache.release(sb4));
            LJ(GuideType.LABEL, activity, str, strLIZ, new Function3<Boolean, String, String, Unit>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.FeedTabGuideManager$onFeedTabGuideLabelClick$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str2, String str3) {
                    String str4 = str2;
                    String str5 = str3;
                    if (!bool.booleanValue()) {
                        C1AS2.LIZIZ.LIZLLL("FeedTabGuideManager", "onFeedTabGuideLabelClick tabLand fail!!");
                    } else {
                        C1AS2 c1as23 = C1AS2.LIZIZ;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("onFeedTabGuideLabelClick tabLand success, build tabLandBackTask finalTabId ");
                        sb5.append(str4);
                        sb5.append(", targetTabId ");
                        sb5.append(str);
                        sb5.append(", originTabId ");
                        sb5.append(strCurrentSelectTab);
                        sb5.append(", finalSchema ");
                        sb5.append(str5);
                        c1as23.LIZLLL("FeedTabGuideManager", StringBuilderCache.release(sb5));
                        if ((activity instanceof IMainActivity) && FeedTabGuideConfigExperiment.LIZ().LIZ() != null) {
                            C14E1 c14e1 = new C14E1(FeedTabGuideConfigExperiment.LIZ().LIZ());
                            if (str4 == null || str4.length() == 0 || str4 == null) {
                                str4 = tabGuideLabelInfo.targetTabId;
                            }
                            c14e1.LJ(str4, strCurrentSelectTab, str5);
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        C1AS2.LIZIZ.LIZLLL("FeedTabGuideManager", "onFeedTabGuideLabelClick targetTabId is null!");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(java.lang.String r5, java.util.Map r6, boolean r7) {
        /*
            java.lang.String r0 = "schema"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            int r0 = r5.length()
            if (r0 != 0) goto L11
            return r5
        L11:
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            java.util.Set r0 = r6.entrySet()
            java.util.Iterator r2 = r0.iterator()
        L1e:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L36
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.Object r0 = r0.getValue()
            r4.put(r1, r0)
            goto L1e
        L36:
            java.lang.String r0 = "tabid"
            r4.remove(r0)
            android.net.Uri r5 = android.net.Uri.parse(r5)
            android.net.Uri$Builder r3 = r5.buildUpon()
            r3.clearQuery()
            java.util.Set r0 = r5.getQueryParameterNames()
            java.util.Iterator r6 = r0.iterator()
        L4e:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L9e
            java.lang.Object r2 = r6.next()
            java.lang.String r2 = (java.lang.String) r2
            boolean r0 = r4.containsKey(r2)
            if (r0 == 0) goto L86
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            if (r7 == 0) goto L75
            java.lang.String r0 = "enter_from"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L86
            java.lang.String r0 = "enter_method"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L86
        L75:
            java.lang.Object r0 = r4.get(r2)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L7f
            java.lang.String r0 = ""
        L7f:
            r3.appendQueryParameter(r2, r0)
        L82:
            r4.remove(r2)
            goto L4e
        L86:
            java.util.List r0 = r5.getQueryParameters(r2)
            java.util.Iterator r1 = r0.iterator()
        L8e:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L82
            java.lang.Object r0 = r1.next()
            java.lang.String r0 = (java.lang.String) r0
            r3.appendQueryParameter(r2, r0)
            goto L8e
        L9e:
            java.util.Set r0 = r4.entrySet()
            java.util.Iterator r2 = r0.iterator()
        La6:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lc2
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            r3.appendQueryParameter(r1, r0)
            goto La6
        Lc2:
            java.lang.String r1 = r3.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.FeedTabGuideManager.LIZ(java.lang.String, java.util.Map, boolean):java.lang.String");
    }

    public static void LJ(GuideType type, FragmentActivity fragmentActivity, String targetTabId, String schema, Function3 callback) {
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (fragmentActivity == null) {
            C1AS2.LIZIZ.LIZLLL("FeedTabGuideManager", "tabLand activity is null");
            callback.invoke(Boolean.FALSE, null, null);
            return;
        }
        if (targetTabId != null && targetTabId.length() != 0 && schema != null && schema.length() != 0) {
            int i = C14EE.LIZ[type.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    Intrinsics.checkNotNullParameter(targetTabId, "targetTabId");
                    Intrinsics.checkNotNullParameter(schema, "schema");
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(C1681220tk5.LIZ);
                    Iterator it = arrayList.iterator();
                    String strLIZ = schema;
                    while (it.hasNext()) {
                        C14EF c14ef = (C14EF) it.next();
                        String strLIZ2 = c14ef.LIZ();
                        if (strLIZ2 != null && strLIZ2.length() != 0 && Intrinsics.areEqual(c14ef.LIZ(), targetTabId)) {
                            strLIZ = LIZ(strLIZ, c14ef.LIZJ(schema), false);
                        }
                    }
                    strLIZIZ = C1BQP.LIZIZ(strLIZ, "FeedTabGuideLandProcessManager_processLabelLanding");
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                Intrinsics.checkNotNullParameter(targetTabId, "targetTabId");
                Intrinsics.checkNotNullParameter(schema, "schema");
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(C1681220tk5.LIZ);
                Iterator it2 = arrayList2.iterator();
                String strLIZ3 = schema;
                while (it2.hasNext()) {
                    C14EF c14ef2 = (C14EF) it2.next();
                    String strLIZ4 = c14ef2.LIZ();
                    if (strLIZ4 != null && strLIZ4.length() != 0 && Intrinsics.areEqual(c14ef2.LIZ(), targetTabId)) {
                        strLIZ3 = LIZ(strLIZ3, c14ef2.LIZIZ(schema), false);
                    }
                }
                strLIZIZ = C1BQP.LIZIZ(strLIZ3, "FeedTabGuideLandProcessManager_processButtonLanding");
            }
            InterfaceC1146810fq8 homeRouteAbility = EzHomePage.INSTANCE.getHomeRouteAbility();
            C1AS2 c1as2 = C1AS2.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tabLand homePageRouteAbility ");
            sb.append(homeRouteAbility);
            c1as2.LIZLLL("FeedTabGuideManager", StringBuilderCache.release(sb));
            if (homeRouteAbility == null) {
                callback.invoke(Boolean.FALSE, null, null);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString(homeRouteAbility.ba0(HomePageTouteBundleKey.Url), strLIZIZ);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("tabLand type ");
            sb2.append(type);
            sb2.append(", homePageRouteAbility ");
            sb2.append(homeRouteAbility);
            sb2.append(" tabLandBundle ");
            sb2.append(bundle);
            c1as2.LIZLLL("FeedTabGuideManager", StringBuilderCache.release(sb2));
            homeRouteAbility.PR(bundle, fragmentActivity, new ALambdaS263S0300000_40(bundle, (Bundle) homeRouteAbility, (InterfaceC1146810fq8) callback, (Function3<? super Boolean, ? super String, ? super String, Unit>) 3));
            return;
        }
        C1AS2 c1as22 = C1AS2.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("tabLand params null tabId ");
        sb3.append(targetTabId);
        sb3.append(", schema ");
        sb3.append(schema);
        c1as22.LIZLLL("FeedTabGuideManager", StringBuilderCache.release(sb3));
        callback.invoke(Boolean.FALSE, null, null);
    }
}
