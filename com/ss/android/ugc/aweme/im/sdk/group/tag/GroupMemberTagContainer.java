package com.ss.android.ugc.aweme.im.sdk.group.tag;

import X.C0XNL;
import X.C1712550uYc;
import X.C1712560uYd;
import X.C1748790vV4;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bd.im.model.group.tag.TagDisplayStyle;
import com.bd.im.model.group.tag.TagItem;
import com.bd.im.model.group.tag.TagLevelItem;
import com.bd.im.model.group.tag.TagModel;
import com.bd.im.model.group.tag.UserTagLevel;
import com.bd.im.model.group.tag.UserTagModel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GroupMemberTagContainer extends LinearLayout {
    public final void LIZJ() {
        C1712550uYc c1712550uYc;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof GroupMemberTagView) && (c1712550uYc = ((GroupMemberTagView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).c) != null && !CollectionsKt___CollectionsKt.contains(GroupMemberTagHelper.LIZ, c1712550uYc.LIZ.getTagKey())) {
                String str = c1712550uYc.LIZLLL;
                String tagKey = c1712550uYc.LIZ.getTagKey();
                String levelKey = c1712550uYc.LIZ.getLevelKey();
                TagItem tagItem = c1712550uYc.LIZ.getTagItem();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("enter_from", c1712550uYc.LJFF);
                C1748790vV4.LJI(str, tagKey, levelKey, tagItem, linkedHashMap);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.tag.GroupMemberTagContainer", "com_ss_android_ugc_aweme_im_sdk_group_tag_GroupMemberTagContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupMemberTagContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        new ArrayList();
    }

    public final void LIZ(List<UserTagModel> list, C1712550uYc params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String str = params.LIZLLL;
        if (TextUtils.isEmpty(str)) {
            setVisibility(8);
            IMLog2.LIZJ(IMModuleTag.GROUP_MEMBER_TAG, "bind, conversationId is null");
        } else {
            LIZIZ(list, GroupMemberTagHelper.LIZLLL(str), params);
        }
    }

    public final void LIZIZ(List<UserTagModel> list, Map<String, TagItem> tagConfig, C1712550uYc params) {
        boolean z;
        GroupMemberTagView groupMemberTagView;
        int iLIZIZ;
        int i;
        boolean z2;
        Intrinsics.checkNotNullParameter(tagConfig, "tagConfig");
        Intrinsics.checkNotNullParameter(params, "params");
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        Iterator<T> it = ViewExtensionKt.LIZ(this).iterator();
        while (it.hasNext()) {
            ((View) it.next()).setVisibility(8);
        }
        int i2 = 0;
        for (UserTagModel userTagModel : list) {
            Set<String> set = GroupMemberTagHelper.LIZ;
            Intrinsics.checkNotNullParameter(userTagModel, "userTagModel");
            String tagKey = userTagModel.getTagKey();
            UserTagLevel userTagLevel = userTagModel.getUserTagLevel();
            TagItem tagItem = (TagItem) ((LinkedHashMap) tagConfig).get(tagKey);
            if (tagItem != null && userTagLevel != null) {
                ArrayList arrayList = new ArrayList();
                List<String> levelKeys = userTagLevel.getLevelKeys();
                if (levelKeys != null) {
                    for (String str : levelKeys) {
                        List<TagLevelItem> levels = tagItem.getLevels();
                        if (levels != null) {
                            for (TagLevelItem tagLevelItem : levels) {
                                TagDisplayStyle tagDisplayStyle = tagLevelItem.getTagDisplayStyle();
                                if (tagDisplayStyle != null && Intrinsics.areEqual(str, tagLevelItem.getLevelKey())) {
                                    Set<String> set2 = GroupMemberTagHelper.LIZ;
                                    Long expire = tagLevelItem.getExpire();
                                    if (expire == null || expire.longValue() <= 0 || expire.longValue() >= GroupMemberTagHelper.LIZIZ()) {
                                        TagModel tagModel = new TagModel();
                                        tagModel.setTagKey(tagKey);
                                        tagModel.setLevelKey(str);
                                        tagModel.setTagDisplayStyle(tagDisplayStyle);
                                        tagModel.setTagItem(tagItem);
                                        arrayList.add(tagModel);
                                    }
                                }
                            }
                        }
                    }
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    TagModel tagModel2 = (TagModel) it2.next();
                    if (i2 < getChildCount()) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i2);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagView");
                        groupMemberTagView = (GroupMemberTagView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                        i = 0;
                    } else {
                        Context context = getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        groupMemberTagView = new GroupMemberTagView(context, null);
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                        if (i2 == 0) {
                            iLIZIZ = 0;
                        } else {
                            iLIZIZ = UExKt.LIZIZ(4);
                        }
                        layoutParams.leftMargin = iLIZIZ;
                        layoutParams.gravity = 16;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(groupMemberTagView, layoutParams);
                        addView(groupMemberTagView);
                        i = 0;
                    }
                    groupMemberTagView.setVisibility(i);
                    params.getClass();
                    C1712560uYd c1712560uYd = new C1712560uYd();
                    TagModel tagModel3 = params.LIZ;
                    Intrinsics.checkNotNullParameter(tagModel3, "tagModel");
                    c1712560uYd.LIZ.LIZ = tagModel3;
                    c1712560uYd.LIZIZ(params.LIZIZ);
                    c1712560uYd.LIZ.LIZJ = params.LIZJ;
                    c1712560uYd.LIZ(params.LIZLLL);
                    c1712560uYd.LIZ.LJ = params.LJ;
                    String enterFrom = params.LJFF;
                    Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                    c1712560uYd.LIZ.LJFF = enterFrom;
                    Intrinsics.checkNotNullParameter(tagModel2, "tagModel");
                    c1712560uYd.LIZ.LIZ = tagModel2;
                    if (params.LIZJ && !CollectionsKt___CollectionsKt.contains(GroupMemberTagHelper.LIZ, userTagModel.getTagKey())) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    C1712550uYc c1712550uYc = c1712560uYd.LIZ;
                    c1712550uYc.LIZJ = z2;
                    groupMemberTagView.LIZ(c1712550uYc);
                    i2++;
                }
            }
        }
    }
}
