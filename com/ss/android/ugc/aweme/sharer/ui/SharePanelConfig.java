package com.ss.android.ugc.aweme.sharer.ui;

import X.InterfaceC1087550eIY;
import X.InterfaceC1093650eSO;
import X.InterfaceC1094210eTI;
import android.view.View;
import com.google.common.collect.Ordering;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sharer.ui.bottomoftitle.SharePanelBottomOfTitleViewTag;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS399S0000000_41;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class SharePanelConfig {
    public final List<SheetAction> actions;
    public final String aid;
    public final boolean banOutsideChannel;
    public SharePanelBottomOfTitleViewTag bottomOfTitleViewTag;
    public final int cancelTitle;
    public final List<InterfaceC1094210eTI> channels;
    public final Map<String, Object> extra;
    public final boolean hideNotInstalledChannel;
    public final InterfaceC1087550eIY imHooker;
    public final InterfaceC1093650eSO listener;
    public final boolean needForwardItem;
    public final boolean noMasking;
    public final int schemeType;
    public final Function0<Boolean> scrollToActionTailIf;
    public final SharePackage sharePackage;
    public final int shareTitle;
    public final float shareTitleAlpha;
    public final int shareTitleColorRes;
    public final boolean supportIm;
    public final ITipParams tipsParams;
    public final View topView;

    public static final class Builder {
        public Ordering<SheetAction> actionComparator;
        public String aid;
        public boolean banOutSideChannel;
        public SharePanelBottomOfTitleViewTag bottomOfTitleViewTag;
        public int cancelTitle;
        public Ordering<InterfaceC1094210eTI> channelComparator;
        public Function1<? super InterfaceC1094210eTI, Boolean> channelFilter;
        public Map<String, Object> extra;
        public InterfaceC1087550eIY imHooker;
        public InterfaceC1093650eSO listener;
        public boolean needForwardItem;
        public boolean noMasking;
        public int schemeType;
        public Function0<Boolean> scrollToActionTailIf;
        public SharePackage sharePackage;
        public int shareTitle;
        public float shareTitleAlpha;
        public int shareTitleColorRes;
        public boolean supportIm;
        public ITipParams tipsParams;
        public View topView;
        public List<InterfaceC1094210eTI> channels = new ArrayList();
        public List<SheetAction> actions = new ArrayList();
        public List<String> bannedChannels = new ArrayList();
        public boolean hideNotInstalledChannel = true;

        public final Builder banOutsideChannel() {
            this.banOutSideChannel = true;
            return this;
        }

        public final Ordering<SheetAction> getActionComparator() {
            return this.actionComparator;
        }

        public final List<SheetAction> getActions() {
            return this.actions;
        }

        public final String getAid() {
            return this.aid;
        }

        public final boolean getBanOutSideChannel() {
            return this.banOutSideChannel;
        }

        public final List<String> getBannedChannels() {
            return this.bannedChannels;
        }

        public final SharePanelBottomOfTitleViewTag getBottomOfTitleViewTag() {
            return this.bottomOfTitleViewTag;
        }

        public final int getCancelTitle() {
            return this.cancelTitle;
        }

        public final Ordering<InterfaceC1094210eTI> getChannelComparator() {
            return this.channelComparator;
        }

        public final Function1<InterfaceC1094210eTI, Boolean> getChannelFilter() {
            return this.channelFilter;
        }

        public final List<InterfaceC1094210eTI> getChannels() {
            return this.channels;
        }

        public final Map<String, Object> getExtra() {
            return this.extra;
        }

        public final boolean getHideNotInstalledChannel() {
            return this.hideNotInstalledChannel;
        }

        public final InterfaceC1087550eIY getImHooker() {
            return this.imHooker;
        }

        public final InterfaceC1093650eSO getListener() {
            return this.listener;
        }

        public final boolean getNeedForwardItem() {
            return this.needForwardItem;
        }

        public final boolean getNoMasking() {
            return this.noMasking;
        }

        public final int getSchemeType() {
            return this.schemeType;
        }

        public final Function0<Boolean> getScrollToActionTailIf() {
            return this.scrollToActionTailIf;
        }

        public final SharePackage getSharePackage() {
            return this.sharePackage;
        }

        public final int getShareTitle() {
            return this.shareTitle;
        }

        public final float getShareTitleAlpha() {
            return this.shareTitleAlpha;
        }

        public final int getShareTitleColorRes() {
            return this.shareTitleColorRes;
        }

        public final boolean getSupportIm() {
            return this.supportIm;
        }

        public final ITipParams getTipsParams() {
            return this.tipsParams;
        }

        public final View getTopView() {
            return this.topView;
        }

        public final SharePanelConfig build() {
            return new SharePanelConfig(this);
        }

        public Builder() {
            Ordering<SheetAction> orderingFrom = Ordering.from(new Comparator() { // from class: X.030U
                @Override // java.util.Comparator
                public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
                    return 0;
                }
            });
            Intrinsics.checkNotNullExpressionValue(orderingFrom, "from(...)");
            this.actionComparator = orderingFrom;
            Ordering<InterfaceC1094210eTI> orderingFrom2 = Ordering.from(new Comparator() { // from class: X.030V
                @Override // java.util.Comparator
                public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
                    return 0;
                }
            });
            Intrinsics.checkNotNullExpressionValue(orderingFrom2, "from(...)");
            this.channelComparator = orderingFrom2;
            this.channelFilter = AFLambdaS399S0000000_41.get$arr$(90);
            this.shareTitleColorRes = R.color.__res_0x7f0618ff;
            this.shareTitleAlpha = 1.0f;
            this.supportIm = true;
            this.aid = "";
            this.extra = new HashMap();
            this.schemeType = -1;
            this.bottomOfTitleViewTag = SharePanelBottomOfTitleViewTag.EMPTY;
        }

        public final Builder cancelTitle(int i) {
            this.cancelTitle = i;
            return this;
        }

        public final Builder hideNotInstalledChannel(boolean z) {
            this.hideNotInstalledChannel = z;
            return this;
        }

        public final Builder needForwardItem(boolean z) {
            this.needForwardItem = z;
            return this;
        }

        public final Builder noMasking(boolean z) {
            this.noMasking = z;
            return this;
        }

        public final void setBanOutSideChannel(boolean z) {
            this.banOutSideChannel = z;
        }

        public final void setCancelTitle(int i) {
            this.cancelTitle = i;
        }

        public final void setHideNotInstalledChannel(boolean z) {
            this.hideNotInstalledChannel = z;
        }

        public final void setImHooker(InterfaceC1087550eIY interfaceC1087550eIY) {
            this.imHooker = interfaceC1087550eIY;
        }

        public final void setListener(InterfaceC1093650eSO interfaceC1093650eSO) {
            this.listener = interfaceC1093650eSO;
        }

        public final void setNeedForwardItem(boolean z) {
            this.needForwardItem = z;
        }

        public final void setNoMasking(boolean z) {
            this.noMasking = z;
        }

        /* renamed from: setSchemeType, reason: collision with other method in class */
        public final void m965setSchemeType(int i) {
            this.schemeType = i;
        }

        public final void setScrollToActionTailIf(Function0<Boolean> function0) {
            this.scrollToActionTailIf = function0;
        }

        public final void setSharePackage(SharePackage sharePackage) {
            this.sharePackage = sharePackage;
        }

        public final void setShareTitle(int i) {
            this.shareTitle = i;
        }

        public final void setShareTitleAlpha(float f) {
            this.shareTitleAlpha = f;
        }

        public final void setShareTitleColorRes(int i) {
            this.shareTitleColorRes = i;
        }

        public final void setSupportIm(boolean z) {
            this.supportIm = z;
        }

        public final Builder setTipsParams(ITipParams iTipParams) {
            this.tipsParams = iTipParams;
            return this;
        }

        public final void setTopView(View view) {
            this.topView = view;
        }

        public final Builder shareTitle(int i) {
            this.shareTitle = i;
            return this;
        }

        public final Builder shareTitleAlpha(float f) {
            this.shareTitleAlpha = f;
            return this;
        }

        public final Builder shareTitleColorRes(int i) {
            this.shareTitleColorRes = i;
            return this;
        }

        public final Builder supportIm(boolean z) {
            this.supportIm = z;
            return this;
        }

        public final Builder aid(String aid) {
            Intrinsics.checkNotNullParameter(aid, "aid");
            this.aid = aid;
            return this;
        }

        public final Builder channelFilter(Function1<? super InterfaceC1094210eTI, Boolean> filter) {
            Intrinsics.checkNotNullParameter(filter, "filter");
            this.channelFilter = filter;
            return this;
        }

        public final Builder extra(Map<String, Object> extra) {
            Intrinsics.checkNotNullParameter(extra, "extra");
            this.extra = extra;
            return this;
        }

        public final Builder imHooker(InterfaceC1087550eIY hooker) {
            Intrinsics.checkNotNullParameter(hooker, "hooker");
            this.imHooker = hooker;
            return this;
        }

        public final Builder listener(InterfaceC1093650eSO listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.listener = listener;
            return this;
        }

        public final Builder scrollToActionTailif(Function0<Boolean> condition) {
            Intrinsics.checkNotNullParameter(condition, "condition");
            this.scrollToActionTailIf = condition;
            return this;
        }

        public final void setActionComparator(Ordering<SheetAction> ordering) {
            Intrinsics.checkNotNullParameter(ordering, "<set-?>");
            this.actionComparator = ordering;
        }

        public final void setActions(List<SheetAction> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.actions = list;
        }

        public final void setAid(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.aid = str;
        }

        public final void setBannedChannels(List<String> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.bannedChannels = list;
        }

        /* renamed from: setBottomOfTitleViewTag, reason: collision with other method in class */
        public final void m964setBottomOfTitleViewTag(SharePanelBottomOfTitleViewTag sharePanelBottomOfTitleViewTag) {
            Intrinsics.checkNotNullParameter(sharePanelBottomOfTitleViewTag, "<set-?>");
            this.bottomOfTitleViewTag = sharePanelBottomOfTitleViewTag;
        }

        public final void setChannelComparator(Ordering<InterfaceC1094210eTI> ordering) {
            Intrinsics.checkNotNullParameter(ordering, "<set-?>");
            this.channelComparator = ordering;
        }

        public final void setChannelFilter(Function1<? super InterfaceC1094210eTI, Boolean> function1) {
            Intrinsics.checkNotNullParameter(function1, "<set-?>");
            this.channelFilter = function1;
        }

        public final void setChannels(List<InterfaceC1094210eTI> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.channels = list;
        }

        public final void setExtra(Map<String, Object> map) {
            Intrinsics.checkNotNullParameter(map, "<set-?>");
            this.extra = map;
        }

        public final Builder setSchemeType(int i) {
            this.schemeType = i;
            return this;
        }

        /* renamed from: setTipsParams, reason: collision with other method in class */
        public final void m966setTipsParams(ITipParams iTipParams) {
            this.tipsParams = iTipParams;
        }

        public final Builder sharePackage(SharePackage sharePackage) {
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            this.sharePackage = sharePackage;
            return this;
        }

        public final Builder addChannel(InterfaceC1094210eTI channel) {
            Intrinsics.checkNotNullParameter(channel, "channel");
            this.channels.add(channel);
            return this;
        }

        public final Builder addChannels(List<? extends InterfaceC1094210eTI> channels) {
            Intrinsics.checkNotNullParameter(channels, "channels");
            this.channels.addAll(channels);
            return this;
        }

        public final Builder addSheetAction(SheetAction action) {
            Intrinsics.checkNotNullParameter(action, "action");
            this.actions.add(action);
            return this;
        }

        public final Builder banChannel(String channelKey) {
            Intrinsics.checkNotNullParameter(channelKey, "channelKey");
            this.bannedChannels.add(channelKey);
            return this;
        }

        public final Builder banChannels(Set<String> channelKeys) {
            Intrinsics.checkNotNullParameter(channelKeys, "channelKeys");
            this.bannedChannels.addAll(channelKeys);
            return this;
        }

        public final Builder resetActions(List<SheetAction> actions) {
            Intrinsics.checkNotNullParameter(actions, "actions");
            this.actions.clear();
            this.actions.addAll(actions);
            return this;
        }

        public final Builder setBottomOfTitleViewTag(SharePanelBottomOfTitleViewTag tag) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            this.bottomOfTitleViewTag = tag;
            return this;
        }

        public final Builder actionComparator(Comparator<SheetAction> comparator) {
            Intrinsics.checkNotNullParameter(comparator, "comparator");
            Ordering<SheetAction> orderingFrom = Ordering.from(comparator);
            Intrinsics.checkNotNullExpressionValue(orderingFrom, "from(...)");
            this.actionComparator = orderingFrom;
            return this;
        }

        public final Builder channelComparator(Comparator<InterfaceC1094210eTI> comparator) {
            Intrinsics.checkNotNullParameter(comparator, "comparator");
            Ordering<InterfaceC1094210eTI> orderingFrom = Ordering.from(comparator);
            Intrinsics.checkNotNullExpressionValue(orderingFrom, "from(...)");
            this.channelComparator = orderingFrom;
            return this;
        }
    }

    public final List<SheetAction> getActions() {
        return this.actions;
    }

    public final String getAid() {
        return this.aid;
    }

    public final boolean getBanOutsideChannel() {
        return this.banOutsideChannel;
    }

    public final SharePanelBottomOfTitleViewTag getBottomOfTitleViewTag() {
        return this.bottomOfTitleViewTag;
    }

    public final int getCancelTitle() {
        return this.cancelTitle;
    }

    public final List<InterfaceC1094210eTI> getChannels() {
        return this.channels;
    }

    public final Map<String, Object> getExtra() {
        return this.extra;
    }

    public final boolean getHideNotInstalledChannel() {
        return this.hideNotInstalledChannel;
    }

    public final InterfaceC1087550eIY getImHooker() {
        return this.imHooker;
    }

    public final InterfaceC1093650eSO getListener() {
        return this.listener;
    }

    public final boolean getNeedForwardItem() {
        return this.needForwardItem;
    }

    public final boolean getNoMasking() {
        return this.noMasking;
    }

    public final int getSchemeType() {
        return this.schemeType;
    }

    public final Function0<Boolean> getScrollToActionTailIf() {
        return this.scrollToActionTailIf;
    }

    public final SharePackage getSharePackage() {
        return this.sharePackage;
    }

    public final int getShareTitle() {
        return this.shareTitle;
    }

    public final float getShareTitleAlpha() {
        return this.shareTitleAlpha;
    }

    public final int getShareTitleColorRes() {
        return this.shareTitleColorRes;
    }

    public final boolean getSupportIm() {
        return this.supportIm;
    }

    public final ITipParams getTipsParams() {
        return this.tipsParams;
    }

    public final View getTopView() {
        return this.topView;
    }

    public final Builder newBuilder() {
        Builder builder = new Builder();
        builder.setChannels(this.channels);
        builder.setActions(this.actions);
        builder.setBanOutSideChannel(this.banOutsideChannel);
        builder.setHideNotInstalledChannel(this.hideNotInstalledChannel);
        builder.setShareTitle(this.shareTitle);
        builder.setShareTitleColorRes(this.shareTitleColorRes);
        builder.setShareTitleAlpha(this.shareTitleAlpha);
        builder.setCancelTitle(this.cancelTitle);
        builder.setSupportIm(this.supportIm);
        builder.setTopView(this.topView);
        builder.setListener(this.listener);
        builder.setImHooker(this.imHooker);
        builder.setScrollToActionTailIf(this.scrollToActionTailIf);
        builder.setNoMasking(this.noMasking);
        builder.setAid(this.aid);
        builder.setNeedForwardItem(this.needForwardItem);
        builder.setExtra(this.extra);
        builder.m966setTipsParams(this.tipsParams);
        builder.m964setBottomOfTitleViewTag(this.bottomOfTitleViewTag);
        return builder;
    }

    public final void setBottomOfTitleViewTag(SharePanelBottomOfTitleViewTag sharePanelBottomOfTitleViewTag) {
        Intrinsics.checkNotNullParameter(sharePanelBottomOfTitleViewTag, "<set-?>");
        this.bottomOfTitleViewTag = sharePanelBottomOfTitleViewTag;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SharePanelConfig(Builder builder) {
        this.bottomOfTitleViewTag = SharePanelBottomOfTitleViewTag.EMPTY;
        Ordering<InterfaceC1094210eTI> channelComparator = builder.getChannelComparator();
        List<InterfaceC1094210eTI> channels = builder.getChannels();
        CollectionsKt__MutableCollectionsKt.removeAll((List) channels, (Function1) new ALambdaS925S0100000_41(builder, 107));
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : channels) {
            if (hashSet.add(((InterfaceC1094210eTI) obj).key())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((Boolean) builder.getChannelFilter().invoke(next)).booleanValue()) {
                arrayList2.add(next);
            }
        }
        List listSortedCopy = channelComparator.sortedCopy(arrayList2);
        Intrinsics.checkNotNullExpressionValue(listSortedCopy, "sortedCopy(...)");
        this.channels = listSortedCopy;
        Ordering<SheetAction> actionComparator = builder.getActionComparator();
        List<SheetAction> actions = builder.getActions();
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : actions) {
            if (hashSet2.add(((SheetAction) obj2).key())) {
                arrayList3.add(obj2);
            }
        }
        List listSortedCopy2 = actionComparator.sortedCopy(arrayList3);
        Intrinsics.checkNotNullExpressionValue(listSortedCopy2, "sortedCopy(...)");
        this.actions = listSortedCopy2;
        this.banOutsideChannel = builder.getBanOutSideChannel();
        this.hideNotInstalledChannel = builder.getHideNotInstalledChannel();
        this.shareTitle = builder.getShareTitle();
        this.shareTitleColorRes = builder.getShareTitleColorRes();
        this.shareTitleAlpha = builder.getShareTitleAlpha();
        this.cancelTitle = builder.getCancelTitle();
        SharePackage sharePackage = builder.getSharePackage();
        Intrinsics.checkNotNull(sharePackage);
        this.sharePackage = sharePackage;
        this.supportIm = builder.getSupportIm();
        this.topView = builder.getTopView();
        this.listener = builder.getListener();
        this.imHooker = builder.getImHooker();
        this.scrollToActionTailIf = builder.getScrollToActionTailIf();
        this.aid = builder.getAid();
        this.noMasking = builder.getNoMasking();
        this.needForwardItem = builder.getNeedForwardItem();
        this.extra = builder.getExtra();
        this.schemeType = builder.getSchemeType();
        this.tipsParams = builder.getTipsParams();
        this.bottomOfTitleViewTag = builder.getBottomOfTitleViewTag();
    }
}
