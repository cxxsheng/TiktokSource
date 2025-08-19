package com.ss.android.ugc.aweme.im.sdk.group;

import X.AbstractC397190Fb0;
import X.C0FQE;
import X.C0G0D;
import X.C0LKR;
import X.C1030470coU;
import X.C1105004Dt;
import X.C1105104Du;
import X.C1740710vI2;
import X.C1750190vXK;
import X.C1750380vXd;
import X.C1754270vdu;
import X.C1754310vdy;
import X.C1754620veT;
import X.C1838230xpK;
import X.C1848800y6N;
import X.C1866710yZG;
import X.C399020Fdx;
import X.C522410KUa;
import Y.ACListenerS45S0100000_8;
import Y.AConsumerS96S0100000_8;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.abtest.SingleChatCreateGroupRelevantUserRecExp;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.group.utils.CreateGroupHelper;
import com.ss.android.ugc.aweme.im.sdk.relations.model.RelationMemberListViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS329S0300000_8;
import kotlin.jvm.internal.ALambdaS34S0000100_36;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes54.dex */
public final class GroupCreateFragment extends BaseSelectFragment<RelationMemberListViewModel> {
    public Map<Integer, View> s = new LinkedHashMap();

    /* renamed from: t, reason: collision with root package name */
    public String f10696t = "";
    public LinkedHashSet<IMContact> u;
    public String v;
    public volatile boolean w;

    @Override // X.AbstractC1866010yY8
    public final String CV() {
        return "group_create";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final int SV(boolean z) {
        return R.drawable.im_ic_titlebar_close;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final int getLayoutResId() {
        return R.layout.__res_0x7f0d183e;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/group/GroupCreateFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "GroupCreateFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void onSearchViewClickGetFocus() {
        C1848800y6N.LJJIJIL();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void _$_clearFindViewByIdCache() {
        this.s.clear();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final boolean handleOnResume() {
        if (UV().sl1()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initViewModel() {
        super.initViewModel();
        UV().vl1(3);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final String getTitle() {
        if (this.p == 12) {
            String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f111246);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        String string2 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f111244);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return string2;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initParams() {
        super.initParams();
        EnterRelationParams enterRelationParams = this.k;
        if (enterRelationParams != null) {
            Intrinsics.checkNotNull(enterRelationParams);
            String str = enterRelationParams.E;
            if (str == null) {
                str = "";
            }
            this.f10696t = str;
            EnterRelationParams enterRelationParams2 = this.k;
            Intrinsics.checkNotNull(enterRelationParams2);
            this.u = enterRelationParams2.x;
            EnterRelationParams enterRelationParams3 = this.k;
            Intrinsics.checkNotNull(enterRelationParams3);
            this.v = enterRelationParams3.A;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initViews() {
        Context context = getContext();
        if (context != null) {
            Drawable drawable = ContextCompat.getDrawable(context, R.drawable.im_index_icon_recent_untouched);
            Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
            Drawable drawable2 = ContextCompat.getDrawable(context, R.drawable.im_index_icon_recent_touched);
            Intrinsics.checkNotNull(drawable2, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
            Bitmap bitmap2 = ((BitmapDrawable) drawable2).getBitmap();
            Drawable drawable3 = ContextCompat.getDrawable(context, R.drawable.im_relation_index_friend_untouched);
            Intrinsics.checkNotNull(drawable3, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
            Bitmap bitmap3 = ((BitmapDrawable) drawable3).getBitmap();
            Drawable drawable4 = ContextCompat.getDrawable(context, R.drawable.im_relation_index_friend);
            Intrinsics.checkNotNull(drawable4, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
            Bitmap bitmap4 = ((BitmapDrawable) drawable4).getBitmap();
            Paint paint = new Paint(1);
            Context context2 = getContext();
            if (context2 != null) {
                paint.setTextSize(UIUtils.dip2Px(context2, 11.0f));
                paint.setTextAlign(Paint.Align.CENTER);
                paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.TextPrimary));
            }
            Drawable drawable5 = ContextCompat.getDrawable(context, R.drawable.im_index_ic_relevant_untouched);
            Intrinsics.checkNotNull(drawable5, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
            Bitmap bitmap5 = ((BitmapDrawable) drawable5).getBitmap();
            Drawable drawable6 = ContextCompat.getDrawable(context, R.drawable.im_index_ic_relevant_touched);
            Intrinsics.checkNotNull(drawable6, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
            Bitmap bitmap6 = ((BitmapDrawable) drawable6).getBitmap();
            C1105004Dt c1105004DtTV = TV();
            c1105004DtTV.LJ = MapsKt__MapsKt.mapOf(TuplesKt.to("recent", new C1105104Du(bitmap, bitmap2)), TuplesKt.to("Friend", new C1105104Du(bitmap3, bitmap4)), TuplesKt.to("relevant", new C1105104Du(bitmap5, bitmap6)));
            c1105004DtTV.LIZ(CollectionsKt__CollectionsKt.mutableListOf("recent", "Friend", "relevant"));
        }
        super.initViews();
        if (this.p != 12) {
            View viewInflate = View.inflate(getContext(), R.layout.__res_0x7f0d1915, null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS45S0100000_8(this, 57));
            viewInflate.setBackground(C1030470coU.LIZ(getContext()));
            addHeaderView(viewInflate);
            UIUtils.updateLayoutMargin(getMemberListView(), -3, (int) UIUtils.dip2Px(getContext(), 8.0f), -3, -3);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void dW() {
        boolean z;
        IMUser iMUser;
        String str;
        LinkedHashSet<IMContact> linkedHashSet;
        Long longOrNull;
        IMUser iMUser2;
        String uid;
        Long longOrNull2;
        IMUser iMUser3;
        String uid2;
        gW();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTitlebarRightClick call:");
        sb.append(this.w);
        CrashlyticsWrapper.log(4, "GroupCreateFragment", StringBuilderCache.release(sb));
        if (this.w) {
            CrashlyticsWrapper.log(4, "GroupCreateFragment", "onTitlebarRightClick isRequesting now,just return!");
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null && activity.isFinishing()) {
            CrashlyticsWrapper.log(4, "GroupCreateFragment", "onTitlebarRightClick isFinishing now,just return!");
            return;
        }
        this.w = true;
        List<IMContact> value = UV().f1555m.getValue();
        if (value != null) {
            String str2 = null;
            if (value.size() == 2) {
                z = false;
                iMUser = null;
                for (IMContact iMContact : value) {
                    if (iMContact instanceof IMUser) {
                        IMUser iMUser4 = (IMUser) iMContact;
                        if (PlatformAbility.LIZIZ.getAccount().LIZIZ(iMUser4.getUid())) {
                            z = true;
                        } else {
                            iMUser = iMUser4;
                        }
                    }
                }
            } else if (value.size() == 1 && (value.get(0) instanceof IMUser)) {
                IMContact iMContact2 = value.get(0);
                Intrinsics.checkNotNull(iMContact2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMUser");
                iMUser = (IMUser) iMContact2;
                z = true;
            } else {
                z = false;
                iMUser = null;
            }
            if (z && iMUser != null && this.p != 12) {
                UV().f1555m.getValue();
                HashMap map = new HashMap();
                map.put("enter_method", this.f10696t);
                C1866710yZG.LJFF("create_private_chat_click", map);
                IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
                Context context = getContext();
                if (context == null) {
                    context = C1740710vI2.LIZJ();
                }
                C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
                c0lkr.LIZIZ = iMUser.getUid();
                c0lkr.LJI = "contact_list";
                c0lkr.LJII = "click_contact";
                EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
                businessExtra.setEnterFromEnum(4);
                c0lkr.LJIIIIZZ = businessExtra;
                iChatRoomServiceLIZIZ.LJJLIIIJJI(context, c0lkr.LIZ(), null);
                this.w = false;
                FragmentActivity activity2 = getActivity();
                if (activity2 != null) {
                    activity2.finish();
                    return;
                }
                return;
            }
            showRequestLoading();
            String str3 = this.f10696t;
            HashMap map2 = new HashMap();
            map2.put("enter_method", str3);
            C1866710yZG.LJFF("create_group_click", map2);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value, 10));
            for (IMContact iMContact3 : value) {
                if ((iMContact3 instanceof IMUser) && (iMUser3 = (IMUser) iMContact3) != null && (uid2 = iMUser3.getUid()) != null) {
                    longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(uid2);
                } else {
                    longOrNull2 = null;
                }
                arrayList.add(Long.valueOf(C0G0D.LJII(longOrNull2)));
            }
            List<Long> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            if (this.p == 12 && (linkedHashSet = this.u) != null) {
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(linkedHashSet, 10));
                Iterator<IMContact> it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    IMContact next = it.next();
                    if ((next instanceof IMUser) && (iMUser2 = (IMUser) next) != null && (uid = iMUser2.getUid()) != null) {
                        longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(uid);
                    } else {
                        longOrNull = null;
                    }
                    arrayList2.add(Long.valueOf(C0G0D.LJII(longOrNull)));
                }
                mutableList.addAll(arrayList2);
            }
            EnterRelationParams enterRelationParams = this.k;
            if (enterRelationParams != null) {
                str = enterRelationParams.F;
            } else {
                str = null;
            }
            C1838230xpK.LIZ(str, this.f10696t);
            CreateGroupHelper createGroupHelper = C1754310vdy.LIZ;
            CreateGroupParams createGroupParams = new CreateGroupParams();
            createGroupParams.addUserIdList(mutableList);
            createGroupParams.setFrom("GroupCreateFragment");
            Pair[] pairArr = new Pair[4];
            EnterRelationParams enterRelationParams2 = this.k;
            if (enterRelationParams2 != null) {
                str2 = enterRelationParams2.F;
            }
            pairArr[0] = TuplesKt.to("enter_from", str2);
            pairArr[1] = TuplesKt.to("enter_method", this.f10696t);
            pairArr[2] = TuplesKt.to("call_from", "GroupCreateFragment");
            pairArr[3] = TuplesKt.to("qos_type", "direct_method");
            createGroupParams.setMobTechnicalExt(MapsKt__MapsKt.mapOf(pairArr));
            createGroupParams.setShowGroupPasswordCard(true);
            createGroupParams.setCallbackForInner(new ALambdaS329S0300000_8(this, (GroupCreateFragment) createGroupParams, (CreateGroupParams) mutableList, (List<Long>) 4));
            createGroupHelper.getClass();
            CreateGroupHelper.LIZ(createGroupParams);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void updateTitleBar() {
        Context contextLIZJ;
        DmtTextView rightTexView;
        Context contextLIZJ2;
        DmtTextView rightTexView2;
        DmtTextView rightTexView3;
        TextPaint paint;
        ViewGroup rightView;
        Context contextLIZJ3;
        DmtTextView rightTexView4;
        Context contextLIZJ4;
        DmtTextView rightTexView5;
        super.updateTitleBar();
        if (UV().rl1()) {
            if (UV().f == 12) {
                if (UV().ql1() >= 1) {
                    ((ImTextTitleBar) _$_findCachedViewById(R.id.title_bar)).setRightText(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113dbb, Integer.valueOf(UV().ql1() + 2)));
                    ViewGroup rightView2 = ((ImTextTitleBar) _$_findCachedViewById(R.id.title_bar)).getRightView();
                    if (rightView2 != null) {
                        rightView2.setEnabled(true);
                    }
                    ((ImTextTitleBar) _$_findCachedViewById(R.id.title_bar)).getRightTexView().getPaint().setFakeBoldText(true);
                    ImTextTitleBar imTextTitleBar = (ImTextTitleBar) _$_findCachedViewById(R.id.title_bar);
                    ImTextTitleBar titleBar = getTitleBar();
                    if (titleBar == null || (rightTexView5 = titleBar.getRightTexView()) == null || (contextLIZJ4 = rightTexView5.getContext()) == null) {
                        contextLIZJ4 = C1740710vI2.LIZJ();
                    }
                    imTextTitleBar.setRightTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(contextLIZJ4, R.color.__res_0x7f06175d));
                    return;
                }
                return;
            }
            if (UV().ql1() > 2) {
                ((ImTextTitleBar) _$_findCachedViewById(R.id.title_bar)).setRightText(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113dbb, Integer.valueOf(UV().ql1())));
                ViewGroup rightView3 = ((ImTextTitleBar) _$_findCachedViewById(R.id.title_bar)).getRightView();
                if (rightView3 != null) {
                    rightView3.setEnabled(true);
                }
                ((ImTextTitleBar) _$_findCachedViewById(R.id.title_bar)).getRightTexView().getPaint().setFakeBoldText(true);
                ImTextTitleBar imTextTitleBar2 = (ImTextTitleBar) _$_findCachedViewById(R.id.title_bar);
                ImTextTitleBar titleBar2 = getTitleBar();
                if (titleBar2 == null || (rightTexView4 = titleBar2.getRightTexView()) == null || (contextLIZJ3 = rightTexView4.getContext()) == null) {
                    contextLIZJ3 = C1740710vI2.LIZJ();
                }
                imTextTitleBar2.setRightTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(contextLIZJ3, R.color.__res_0x7f06175d));
                return;
            }
            if (UV().ql1() != 2) {
                return;
            }
            boolean z = false;
            for (IMContact iMContact : UV().pl1()) {
                if ((iMContact instanceof IMUser) && PlatformAbility.LIZIZ.getAccount().LIZIZ(((IMUser) iMContact).getUid())) {
                    z = true;
                }
            }
            if (z) {
                ImTextTitleBar titleBar3 = getTitleBar();
                if (titleBar3 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113fda));
                    sb.append('(');
                    sb.append(UV().ql1());
                    sb.append(')');
                    titleBar3.setRightText(StringBuilderCache.release(sb));
                }
                ImTextTitleBar titleBar4 = getTitleBar();
                if (titleBar4 != null && (rightView = titleBar4.getRightView()) != null) {
                    rightView.setEnabled(true);
                }
                ImTextTitleBar titleBar5 = getTitleBar();
                if (titleBar5 != null && (rightTexView3 = titleBar5.getRightTexView()) != null && (paint = rightTexView3.getPaint()) != null) {
                    paint.setFakeBoldText(true);
                }
                ImTextTitleBar titleBar6 = getTitleBar();
                if (titleBar6 == null) {
                    return;
                }
                ImTextTitleBar titleBar7 = getTitleBar();
                if (titleBar7 == null || (rightTexView2 = titleBar7.getRightTexView()) == null || (contextLIZJ2 = rightTexView2.getContext()) == null) {
                    contextLIZJ2 = C1740710vI2.LIZJ();
                }
                titleBar6.setRightTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(contextLIZJ2, R.color.__res_0x7f060156));
                return;
            }
            ((ImTextTitleBar) _$_findCachedViewById(R.id.title_bar)).setRightText(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113dbb, Integer.valueOf(UV().ql1())));
            ViewGroup rightView4 = ((ImTextTitleBar) _$_findCachedViewById(R.id.title_bar)).getRightView();
            if (rightView4 != null) {
                rightView4.setEnabled(true);
            }
            ((ImTextTitleBar) _$_findCachedViewById(R.id.title_bar)).getRightTexView().getPaint().setFakeBoldText(true);
            ImTextTitleBar imTextTitleBar3 = (ImTextTitleBar) _$_findCachedViewById(R.id.title_bar);
            ImTextTitleBar titleBar8 = getTitleBar();
            if (titleBar8 == null || (rightTexView = titleBar8.getRightTexView()) == null || (contextLIZJ = rightTexView.getContext()) == null) {
                contextLIZJ = C1740710vI2.LIZJ();
            }
            imTextTitleBar3.setRightTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(contextLIZJ, R.color.__res_0x7f06175d));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final View _$_findCachedViewById(int i) {
        if (this.s == null) {
            this.s = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.s.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.s.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final AbstractC397190Fb0 IV(FragmentActivity lifecycleOwner) throws IllegalAccessException {
        ViewModel viewModel;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        ALambdaS892S0100000_8 aLambdaS892S0100000_8 = new ALambdaS892S0100000_8(this, 244);
        if (lifecycleOwner instanceof Fragment) {
            viewModel = ViewModelProviders.of((Fragment) lifecycleOwner, this.f10833m).get(RelationMemberListViewModel.class.getName(), (Class<ViewModel>) RelationMemberListViewModel.class);
            aLambdaS892S0100000_8.invoke(viewModel);
        } else if (lifecycleOwner instanceof FragmentActivity) {
            viewModel = ViewModelProviders.of(lifecycleOwner, this.f10833m).get(RelationMemberListViewModel.class.getName(), (Class<ViewModel>) RelationMemberListViewModel.class);
            aLambdaS892S0100000_8.invoke(viewModel);
        } else {
            throw new IllegalAccessException("owner must be either FragmentActivity or Fragment");
        }
        return (AbstractC397190Fb0) viewModel;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String str;
        LifecycleCoroutineScope lifecycleScope;
        String str2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (SingleChatCreateGroupRelevantUserRecExp.LIZ() && this.p == 12 && (str2 = this.v) != null && str2.length() != 0) {
            long jLJ = C522410KUa.LJ(C0FQE.LIZ());
            long jLJ2 = C1754620veT.LJ(this.v);
            if (jLJ > 0 && jLJ2 > 0 && C399020Fdx.LIZ(String.valueOf(jLJ2))) {
                try {
                    C1750380vXd.LIZ.getFollowBothUsers(Long.valueOf(jLJ), Long.valueOf(jLJ2)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS96S0100000_8(new ALambdaS34S0000100_36(jLJ2, 14), 15), new AConsumerS96S0100000_8(AFLambdaS360S0000000_8.get$arr$(215), 15));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.gro29", "gfolbot3usli", "java/lang/Exception", ProfileManager.VERSION);
                    IMModuleTag iMModuleTag = IMModuleTag.GROUP_CREATE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getFollowBothUsers error ");
                    String message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    sb.append(message);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                }
            }
        }
        if (SingleChatCreateGroupRelevantUserRecExp.LIZ() && getContext() != null && this.p == 12 && (str = this.v) != null && str.length() != 0) {
            long jLJ3 = C1754620veT.LJ(this.v);
            if (jLJ3 > 0) {
                IMKevaConfig.Companion.getClass();
                try {
                    List list = (List) GsonUtil.LIZIZ(C1750190vXK.LIZ().getSingleChatBothFollowUids(String.valueOf(jLJ3)), new TypeToken<List<? extends String>>() { // from class: X.088m
                    }.getType());
                    if (list != null && !list.isEmpty()) {
                        UV().V0 = true;
                        Context contextRequireContext = requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                        LifecycleOwner lifecycleOwner = ContextExtKt.getLifecycleOwner(contextRequireContext);
                        if (lifecycleOwner == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) == null) {
                            return;
                        }
                        BuildersKt__Builders_commonKt.launch$default(lifecycleScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new GroupCreateFragment$handleInjectUser$1(list, this, null), 2, null);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.gr.gro29", "hinjus", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void latestSelectContactCallback(IMContact iMContact, int i, boolean z, boolean z2) {
        String str;
        if (z) {
            if (z2) {
                str = "select";
            } else {
                str = "cancel";
            }
            C1848800y6N.LJJIJL(i, str);
        }
    }
}
