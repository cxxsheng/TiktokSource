package com.ss.android.ugc.aweme.innerpush.api.model;

import android.view.View;
import com.ss.android.ugc.aweme.innerpush.api.banner.AvatarResType;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerColorRes;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerImgRes;
import com.ss.android.ugc.aweme.innerpush.api.banner.ChatIconRes;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class NormativeBannerBuildParams extends BaseBannerBuildParam {
    public Function3<? super View, ? super View, ? super View, Unit> action1Listener;
    public Function0<Unit> action2Listener;
    public double avatarCustomML;
    public View avatarCustomView;
    public BannerImgRes avatarIconImgRes;
    public BannerImgRes avatarLeftImgRes;
    public BannerImgRes avatarRightImgRes;
    public BannerImgRes avatarSmallIconImgRes;
    public boolean avatarSmallIconPaintGreen;
    public String avatarStyle;
    public String bannerStyle;
    public ChatIconRes chatIcon;
    public ChatIconRes chatIcon2;
    public boolean checkDescriptionEmoji;
    public boolean checkTailTextEmoji;
    public Function1<? super Boolean, Unit> closeListener;
    public CharSequence description;
    public CharSequence descriptionFirst;
    public String descriptionIcon;
    public boolean emphasizedButton;
    public int[] firstLineOrder;
    public NormativeBannerMobParams mobParams;
    public String nameTag;
    public BannerColorRes nameTagBgColor;
    public BannerColorRes nameTagTextColor;
    public InnerPushMessage pushMessage;
    public Function0<Unit> rootViewClickListener;
    public int[] secondLineOrder;
    public Boolean tailArrow;
    public BannerColorRes tailCircleLayerBgColorInt;
    public BannerImgRes tailCircleLayerImgRes;
    public BannerImgRes tailCoverImgRes;
    public BannerImgRes tailLeftImgRes;
    public BannerImgRes tailRightImgRes;
    public CharSequence tailText;
    public BannerImgRes tailTextImg;
    public String title;
    public String titleSecond;

    public final NormativeBannerBuildParams copy(InnerPushMessage innerPushMessage, String bannerStyle, String avatarStyle, View view, double d, BannerImgRes avatarLeftImgRes, BannerImgRes avatarRightImgRes, BannerImgRes avatarIconImgRes, BannerImgRes avatarSmallIconImgRes, boolean z, String str, ChatIconRes chatIcon, String str2, BannerColorRes nameTagTextColor, BannerColorRes nameTagBgColor, String str3, ChatIconRes chatIcon2, CharSequence charSequence, CharSequence charSequence2, String str4, boolean z2, CharSequence charSequence3, BannerImgRes tailTextImg, boolean z3, boolean z4, Boolean bool, BannerImgRes tailCoverImgRes, BannerImgRes tailCircleLayerImgRes, BannerColorRes tailCircleLayerBgColorInt, BannerImgRes tailLeftImgRes, BannerImgRes tailRightImgRes, Function0<Unit> function0, Function1<? super Boolean, Unit> function1, Function3<? super View, ? super View, ? super View, Unit> function3, Function0<Unit> function02, NormativeBannerMobParams normativeBannerMobParams, int[] firstLineOrder, int[] secondLineOrder) {
        Intrinsics.checkNotNullParameter(bannerStyle, "bannerStyle");
        Intrinsics.checkNotNullParameter(avatarStyle, "avatarStyle");
        Intrinsics.checkNotNullParameter(avatarLeftImgRes, "avatarLeftImgRes");
        Intrinsics.checkNotNullParameter(avatarRightImgRes, "avatarRightImgRes");
        Intrinsics.checkNotNullParameter(avatarIconImgRes, "avatarIconImgRes");
        Intrinsics.checkNotNullParameter(avatarSmallIconImgRes, "avatarSmallIconImgRes");
        Intrinsics.checkNotNullParameter(chatIcon, "chatIcon");
        Intrinsics.checkNotNullParameter(nameTagTextColor, "nameTagTextColor");
        Intrinsics.checkNotNullParameter(nameTagBgColor, "nameTagBgColor");
        Intrinsics.checkNotNullParameter(chatIcon2, "chatIcon2");
        Intrinsics.checkNotNullParameter(tailTextImg, "tailTextImg");
        Intrinsics.checkNotNullParameter(tailCoverImgRes, "tailCoverImgRes");
        Intrinsics.checkNotNullParameter(tailCircleLayerImgRes, "tailCircleLayerImgRes");
        Intrinsics.checkNotNullParameter(tailCircleLayerBgColorInt, "tailCircleLayerBgColorInt");
        Intrinsics.checkNotNullParameter(tailLeftImgRes, "tailLeftImgRes");
        Intrinsics.checkNotNullParameter(tailRightImgRes, "tailRightImgRes");
        Intrinsics.checkNotNullParameter(firstLineOrder, "firstLineOrder");
        Intrinsics.checkNotNullParameter(secondLineOrder, "secondLineOrder");
        return new NormativeBannerBuildParams(innerPushMessage, bannerStyle, avatarStyle, view, d, avatarLeftImgRes, avatarRightImgRes, avatarIconImgRes, avatarSmallIconImgRes, z, str, chatIcon, str2, nameTagTextColor, nameTagBgColor, str3, chatIcon2, charSequence, charSequence2, str4, z2, charSequence3, tailTextImg, z3, z4, bool, tailCoverImgRes, tailCircleLayerImgRes, tailCircleLayerBgColorInt, tailLeftImgRes, tailRightImgRes, function0, function1, function3, function02, normativeBannerMobParams, firstLineOrder, secondLineOrder);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NormativeBannerBuildParams)) {
            return false;
        }
        NormativeBannerBuildParams normativeBannerBuildParams = (NormativeBannerBuildParams) obj;
        return Intrinsics.areEqual(this.pushMessage, normativeBannerBuildParams.pushMessage) && Intrinsics.areEqual(this.bannerStyle, normativeBannerBuildParams.bannerStyle) && Intrinsics.areEqual(this.avatarStyle, normativeBannerBuildParams.avatarStyle) && Intrinsics.areEqual(this.avatarCustomView, normativeBannerBuildParams.avatarCustomView) && Double.compare(this.avatarCustomML, normativeBannerBuildParams.avatarCustomML) == 0 && Intrinsics.areEqual(this.avatarLeftImgRes, normativeBannerBuildParams.avatarLeftImgRes) && Intrinsics.areEqual(this.avatarRightImgRes, normativeBannerBuildParams.avatarRightImgRes) && Intrinsics.areEqual(this.avatarIconImgRes, normativeBannerBuildParams.avatarIconImgRes) && Intrinsics.areEqual(this.avatarSmallIconImgRes, normativeBannerBuildParams.avatarSmallIconImgRes) && this.avatarSmallIconPaintGreen == normativeBannerBuildParams.avatarSmallIconPaintGreen && Intrinsics.areEqual(this.title, normativeBannerBuildParams.title) && Intrinsics.areEqual(this.chatIcon, normativeBannerBuildParams.chatIcon) && Intrinsics.areEqual(this.nameTag, normativeBannerBuildParams.nameTag) && Intrinsics.areEqual(this.nameTagTextColor, normativeBannerBuildParams.nameTagTextColor) && Intrinsics.areEqual(this.nameTagBgColor, normativeBannerBuildParams.nameTagBgColor) && Intrinsics.areEqual(this.titleSecond, normativeBannerBuildParams.titleSecond) && Intrinsics.areEqual(this.chatIcon2, normativeBannerBuildParams.chatIcon2) && Intrinsics.areEqual(this.description, normativeBannerBuildParams.description) && Intrinsics.areEqual(this.descriptionFirst, normativeBannerBuildParams.descriptionFirst) && Intrinsics.areEqual(this.descriptionIcon, normativeBannerBuildParams.descriptionIcon) && this.checkDescriptionEmoji == normativeBannerBuildParams.checkDescriptionEmoji && Intrinsics.areEqual(this.tailText, normativeBannerBuildParams.tailText) && Intrinsics.areEqual(this.tailTextImg, normativeBannerBuildParams.tailTextImg) && this.emphasizedButton == normativeBannerBuildParams.emphasizedButton && this.checkTailTextEmoji == normativeBannerBuildParams.checkTailTextEmoji && Intrinsics.areEqual(this.tailArrow, normativeBannerBuildParams.tailArrow) && Intrinsics.areEqual(this.tailCoverImgRes, normativeBannerBuildParams.tailCoverImgRes) && Intrinsics.areEqual(this.tailCircleLayerImgRes, normativeBannerBuildParams.tailCircleLayerImgRes) && Intrinsics.areEqual(this.tailCircleLayerBgColorInt, normativeBannerBuildParams.tailCircleLayerBgColorInt) && Intrinsics.areEqual(this.tailLeftImgRes, normativeBannerBuildParams.tailLeftImgRes) && Intrinsics.areEqual(this.tailRightImgRes, normativeBannerBuildParams.tailRightImgRes) && Intrinsics.areEqual(this.rootViewClickListener, normativeBannerBuildParams.rootViewClickListener) && Intrinsics.areEqual(this.closeListener, normativeBannerBuildParams.closeListener) && Intrinsics.areEqual(this.action1Listener, normativeBannerBuildParams.action1Listener) && Intrinsics.areEqual(this.action2Listener, normativeBannerBuildParams.action2Listener) && Intrinsics.areEqual(this.mobParams, normativeBannerBuildParams.mobParams) && Intrinsics.areEqual(this.firstLineOrder, normativeBannerBuildParams.firstLineOrder) && Intrinsics.areEqual(this.secondLineOrder, normativeBannerBuildParams.secondLineOrder);
    }

    public int hashCode() {
        InnerPushMessage innerPushMessage = this.pushMessage;
        int iHashCode = (((((innerPushMessage == null ? 0 : innerPushMessage.hashCode()) * 31) + this.bannerStyle.hashCode()) * 31) + this.avatarStyle.hashCode()) * 31;
        View view = this.avatarCustomView;
        int iHashCode2 = (iHashCode + (view == null ? 0 : view.hashCode())) * 31;
        long jDoubleToLongBits = Double.doubleToLongBits(this.avatarCustomML);
        int iHashCode3 = (((((((((((iHashCode2 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31) + this.avatarLeftImgRes.hashCode()) * 31) + this.avatarRightImgRes.hashCode()) * 31) + this.avatarIconImgRes.hashCode()) * 31) + this.avatarSmallIconImgRes.hashCode()) * 31) + (this.avatarSmallIconPaintGreen ? 1231 : 1237)) * 31;
        String str = this.title;
        int iHashCode4 = (((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31) + this.chatIcon.hashCode()) * 31;
        String str2 = this.nameTag;
        int iHashCode5 = (((((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.nameTagTextColor.hashCode()) * 31) + this.nameTagBgColor.hashCode()) * 31;
        String str3 = this.titleSecond;
        int iHashCode6 = (((iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.chatIcon2.hashCode()) * 31;
        CharSequence charSequence = this.description;
        int iHashCode7 = (iHashCode6 + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        CharSequence charSequence2 = this.descriptionFirst;
        int iHashCode8 = (iHashCode7 + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
        String str4 = this.descriptionIcon;
        int iHashCode9 = (((iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.checkDescriptionEmoji ? 1231 : 1237)) * 31;
        CharSequence charSequence3 = this.tailText;
        int iHashCode10 = (((((((iHashCode9 + (charSequence3 == null ? 0 : charSequence3.hashCode())) * 31) + this.tailTextImg.hashCode()) * 31) + (this.emphasizedButton ? 1231 : 1237)) * 31) + (this.checkTailTextEmoji ? 1231 : 1237)) * 31;
        Boolean bool = this.tailArrow;
        int iHashCode11 = (((((((((((iHashCode10 + (bool == null ? 0 : bool.hashCode())) * 31) + this.tailCoverImgRes.hashCode()) * 31) + this.tailCircleLayerImgRes.hashCode()) * 31) + this.tailCircleLayerBgColorInt.hashCode()) * 31) + this.tailLeftImgRes.hashCode()) * 31) + this.tailRightImgRes.hashCode()) * 31;
        Function0<Unit> function0 = this.rootViewClickListener;
        int iHashCode12 = (iHashCode11 + (function0 == null ? 0 : function0.hashCode())) * 31;
        Function1<? super Boolean, Unit> function1 = this.closeListener;
        int iHashCode13 = (iHashCode12 + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function3<? super View, ? super View, ? super View, Unit> function3 = this.action1Listener;
        int iHashCode14 = (iHashCode13 + (function3 == null ? 0 : function3.hashCode())) * 31;
        Function0<Unit> function02 = this.action2Listener;
        int iHashCode15 = (iHashCode14 + (function02 == null ? 0 : function02.hashCode())) * 31;
        NormativeBannerMobParams normativeBannerMobParams = this.mobParams;
        return ((((iHashCode15 + (normativeBannerMobParams != null ? normativeBannerMobParams.hashCode() : 0)) * 31) + Arrays.hashCode(this.firstLineOrder)) * 31) + Arrays.hashCode(this.secondLineOrder);
    }

    public String toString() {
        return "NormativeBannerBuildParams(pushMessage=" + this.pushMessage + ", bannerStyle=" + this.bannerStyle + ", avatarStyle=" + this.avatarStyle + ", avatarCustomView=" + this.avatarCustomView + ", avatarCustomML=" + this.avatarCustomML + ", avatarLeftImgRes=" + this.avatarLeftImgRes + ", avatarRightImgRes=" + this.avatarRightImgRes + ", avatarIconImgRes=" + this.avatarIconImgRes + ", avatarSmallIconImgRes=" + this.avatarSmallIconImgRes + ", avatarSmallIconPaintGreen=" + this.avatarSmallIconPaintGreen + ", title=" + this.title + ", chatIcon=" + this.chatIcon + ", nameTag=" + this.nameTag + ", nameTagTextColor=" + this.nameTagTextColor + ", nameTagBgColor=" + this.nameTagBgColor + ", titleSecond=" + this.titleSecond + ", chatIcon2=" + this.chatIcon2 + ", description=" + ((Object) this.description) + ", descriptionFirst=" + ((Object) this.descriptionFirst) + ", descriptionIcon=" + this.descriptionIcon + ", checkDescriptionEmoji=" + this.checkDescriptionEmoji + ", tailText=" + ((Object) this.tailText) + ", tailTextImg=" + this.tailTextImg + ", emphasizedButton=" + this.emphasizedButton + ", checkTailTextEmoji=" + this.checkTailTextEmoji + ", tailArrow=" + this.tailArrow + ", tailCoverImgRes=" + this.tailCoverImgRes + ", tailCircleLayerImgRes=" + this.tailCircleLayerImgRes + ", tailCircleLayerBgColorInt=" + this.tailCircleLayerBgColorInt + ", tailLeftImgRes=" + this.tailLeftImgRes + ", tailRightImgRes=" + this.tailRightImgRes + ", rootViewClickListener=" + this.rootViewClickListener + ", closeListener=" + this.closeListener + ", action1Listener=" + this.action1Listener + ", action2Listener=" + this.action2Listener + ", mobParams=" + this.mobParams + ", firstLineOrder=" + Arrays.toString(this.firstLineOrder) + ", secondLineOrder=" + Arrays.toString(this.secondLineOrder) + ')';
    }

    public final Function3<View, View, View, Unit> getAction1Listener() {
        return this.action1Listener;
    }

    public final Function0<Unit> getAction2Listener() {
        return this.action2Listener;
    }

    public final double getAvatarCustomML() {
        return this.avatarCustomML;
    }

    public final View getAvatarCustomView() {
        return this.avatarCustomView;
    }

    public final BannerImgRes getAvatarIconImgRes() {
        return this.avatarIconImgRes;
    }

    public final BannerImgRes getAvatarLeftImgRes() {
        return this.avatarLeftImgRes;
    }

    public final BannerImgRes getAvatarRightImgRes() {
        return this.avatarRightImgRes;
    }

    public final BannerImgRes getAvatarSmallIconImgRes() {
        return this.avatarSmallIconImgRes;
    }

    public final boolean getAvatarSmallIconPaintGreen() {
        return this.avatarSmallIconPaintGreen;
    }

    public final String getAvatarStyle() {
        return this.avatarStyle;
    }

    public final String getBannerStyle() {
        return this.bannerStyle;
    }

    public final ChatIconRes getChatIcon() {
        return this.chatIcon;
    }

    public final ChatIconRes getChatIcon2() {
        return this.chatIcon2;
    }

    public final boolean getCheckDescriptionEmoji() {
        return this.checkDescriptionEmoji;
    }

    public final boolean getCheckTailTextEmoji() {
        return this.checkTailTextEmoji;
    }

    public final Function1<Boolean, Unit> getCloseListener() {
        return this.closeListener;
    }

    public final CharSequence getDescription() {
        return this.description;
    }

    public final CharSequence getDescriptionFirst() {
        return this.descriptionFirst;
    }

    public final String getDescriptionIcon() {
        return this.descriptionIcon;
    }

    public final boolean getEmphasizedButton() {
        return this.emphasizedButton;
    }

    public final int[] getFirstLineOrder() {
        return this.firstLineOrder;
    }

    public final NormativeBannerMobParams getMobParams() {
        return this.mobParams;
    }

    public final String getNameTag() {
        return this.nameTag;
    }

    public final BannerColorRes getNameTagBgColor() {
        return this.nameTagBgColor;
    }

    public final BannerColorRes getNameTagTextColor() {
        return this.nameTagTextColor;
    }

    public final InnerPushMessage getPushMessage() {
        return this.pushMessage;
    }

    public final Function0<Unit> getRootViewClickListener() {
        return this.rootViewClickListener;
    }

    public final int[] getSecondLineOrder() {
        return this.secondLineOrder;
    }

    public final Boolean getTailArrow() {
        return this.tailArrow;
    }

    public final BannerColorRes getTailCircleLayerBgColorInt() {
        return this.tailCircleLayerBgColorInt;
    }

    public final BannerImgRes getTailCircleLayerImgRes() {
        return this.tailCircleLayerImgRes;
    }

    public final BannerImgRes getTailCoverImgRes() {
        return this.tailCoverImgRes;
    }

    public final BannerImgRes getTailLeftImgRes() {
        return this.tailLeftImgRes;
    }

    public final BannerImgRes getTailRightImgRes() {
        return this.tailRightImgRes;
    }

    public final CharSequence getTailText() {
        return this.tailText;
    }

    public final BannerImgRes getTailTextImg() {
        return this.tailTextImg;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTitleSecond() {
        return this.titleSecond;
    }

    public final void onDestroy() {
        this.action2Listener = null;
        this.action1Listener = null;
        this.closeListener = null;
        this.rootViewClickListener = null;
    }

    public NormativeBannerBuildParams() {
        this(null, "", "", null, 0.0d, new BannerImgRes(null, null, -1, AvatarResType.STATIC, "", 0), new BannerImgRes(null, null, -1, AvatarResType.STATIC, "", 0), new BannerImgRes(null, null, -1, AvatarResType.STATIC, "", 0), new BannerImgRes(null, null, -1, AvatarResType.STATIC, "", 0), false, "", new ChatIconRes(null, null, null, null, 15, null), "", new BannerColorRes(null, 0, 3, null), new BannerColorRes(null, 0, 3, null), "", new ChatIconRes(null, null, null, null, 15, null), null, "", "", false, null, new BannerImgRes(null, null, -1, AvatarResType.STATIC, "", 0), false, false, Boolean.FALSE, new BannerImgRes(null, null, -1, AvatarResType.STATIC, "", 0), new BannerImgRes(null, null, -1, AvatarResType.STATIC, "", 0), new BannerColorRes(null, 0, 3, null), new BannerImgRes(null, null, -1, AvatarResType.STATIC, "", 0), new BannerImgRes(null, null, -1, AvatarResType.STATIC, "", 0), null, null, null, null, null, new int[]{0, 1, 2, 3}, new int[]{0, 1, 2});
    }

    public final void setAction1Listener(Function3<? super View, ? super View, ? super View, Unit> function3) {
        this.action1Listener = function3;
    }

    public final void setAction2Listener(Function0<Unit> function0) {
        this.action2Listener = function0;
    }

    public final void setAvatarCustomML(double d) {
        this.avatarCustomML = d;
    }

    public final void setAvatarCustomView(View view) {
        this.avatarCustomView = view;
    }

    public final void setAvatarSmallIconPaintGreen(boolean z) {
        this.avatarSmallIconPaintGreen = z;
    }

    public final void setCheckDescriptionEmoji(boolean z) {
        this.checkDescriptionEmoji = z;
    }

    public final void setCheckTailTextEmoji(boolean z) {
        this.checkTailTextEmoji = z;
    }

    public final void setCloseListener(Function1<? super Boolean, Unit> function1) {
        this.closeListener = function1;
    }

    public final void setDescription(CharSequence charSequence) {
        this.description = charSequence;
    }

    public final void setDescriptionFirst(CharSequence charSequence) {
        this.descriptionFirst = charSequence;
    }

    public final void setDescriptionIcon(String str) {
        this.descriptionIcon = str;
    }

    public final void setEmphasizedButton(boolean z) {
        this.emphasizedButton = z;
    }

    public final void setMobParams(NormativeBannerMobParams normativeBannerMobParams) {
        this.mobParams = normativeBannerMobParams;
    }

    public final void setNameTag(String str) {
        this.nameTag = str;
    }

    public final void setPushMessage(InnerPushMessage innerPushMessage) {
        this.pushMessage = innerPushMessage;
    }

    public final void setRootViewClickListener(Function0<Unit> function0) {
        this.rootViewClickListener = function0;
    }

    public final void setTailArrow(Boolean bool) {
        this.tailArrow = bool;
    }

    public final void setTailText(CharSequence charSequence) {
        this.tailText = charSequence;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setTitleSecond(String str) {
        this.titleSecond = str;
    }

    public final void setAvatarIconImgRes(BannerImgRes bannerImgRes) {
        Intrinsics.checkNotNullParameter(bannerImgRes, "<set-?>");
        this.avatarIconImgRes = bannerImgRes;
    }

    public final void setAvatarLeftImgRes(BannerImgRes bannerImgRes) {
        Intrinsics.checkNotNullParameter(bannerImgRes, "<set-?>");
        this.avatarLeftImgRes = bannerImgRes;
    }

    public final void setAvatarRightImgRes(BannerImgRes bannerImgRes) {
        Intrinsics.checkNotNullParameter(bannerImgRes, "<set-?>");
        this.avatarRightImgRes = bannerImgRes;
    }

    public final void setAvatarSmallIconImgRes(BannerImgRes bannerImgRes) {
        Intrinsics.checkNotNullParameter(bannerImgRes, "<set-?>");
        this.avatarSmallIconImgRes = bannerImgRes;
    }

    public final void setAvatarStyle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.avatarStyle = str;
    }

    public final void setBannerStyle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bannerStyle = str;
    }

    public final void setChatIcon(ChatIconRes chatIconRes) {
        Intrinsics.checkNotNullParameter(chatIconRes, "<set-?>");
        this.chatIcon = chatIconRes;
    }

    public final void setChatIcon2(ChatIconRes chatIconRes) {
        Intrinsics.checkNotNullParameter(chatIconRes, "<set-?>");
        this.chatIcon2 = chatIconRes;
    }

    public final void setFirstLineOrder(int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "<set-?>");
        this.firstLineOrder = iArr;
    }

    public final void setNameTagBgColor(BannerColorRes bannerColorRes) {
        Intrinsics.checkNotNullParameter(bannerColorRes, "<set-?>");
        this.nameTagBgColor = bannerColorRes;
    }

    public final void setNameTagTextColor(BannerColorRes bannerColorRes) {
        Intrinsics.checkNotNullParameter(bannerColorRes, "<set-?>");
        this.nameTagTextColor = bannerColorRes;
    }

    public final void setSecondLineOrder(int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "<set-?>");
        this.secondLineOrder = iArr;
    }

    public final void setTailCircleLayerBgColorInt(BannerColorRes bannerColorRes) {
        Intrinsics.checkNotNullParameter(bannerColorRes, "<set-?>");
        this.tailCircleLayerBgColorInt = bannerColorRes;
    }

    public final void setTailCircleLayerImgRes(BannerImgRes bannerImgRes) {
        Intrinsics.checkNotNullParameter(bannerImgRes, "<set-?>");
        this.tailCircleLayerImgRes = bannerImgRes;
    }

    public final void setTailCoverImgRes(BannerImgRes bannerImgRes) {
        Intrinsics.checkNotNullParameter(bannerImgRes, "<set-?>");
        this.tailCoverImgRes = bannerImgRes;
    }

    public final void setTailLeftImgRes(BannerImgRes bannerImgRes) {
        Intrinsics.checkNotNullParameter(bannerImgRes, "<set-?>");
        this.tailLeftImgRes = bannerImgRes;
    }

    public final void setTailRightImgRes(BannerImgRes bannerImgRes) {
        Intrinsics.checkNotNullParameter(bannerImgRes, "<set-?>");
        this.tailRightImgRes = bannerImgRes;
    }

    public final void setTailTextImg(BannerImgRes bannerImgRes) {
        Intrinsics.checkNotNullParameter(bannerImgRes, "<set-?>");
        this.tailTextImg = bannerImgRes;
    }

    public NormativeBannerBuildParams(InnerPushMessage innerPushMessage, String bannerStyle, String avatarStyle, View view, double d, BannerImgRes avatarLeftImgRes, BannerImgRes avatarRightImgRes, BannerImgRes avatarIconImgRes, BannerImgRes avatarSmallIconImgRes, boolean z, String str, ChatIconRes chatIcon, String str2, BannerColorRes nameTagTextColor, BannerColorRes nameTagBgColor, String str3, ChatIconRes chatIcon2, CharSequence charSequence, CharSequence charSequence2, String str4, boolean z2, CharSequence charSequence3, BannerImgRes tailTextImg, boolean z3, boolean z4, Boolean bool, BannerImgRes tailCoverImgRes, BannerImgRes tailCircleLayerImgRes, BannerColorRes tailCircleLayerBgColorInt, BannerImgRes tailLeftImgRes, BannerImgRes tailRightImgRes, Function0<Unit> function0, Function1<? super Boolean, Unit> function1, Function3<? super View, ? super View, ? super View, Unit> function3, Function0<Unit> function02, NormativeBannerMobParams normativeBannerMobParams, int[] firstLineOrder, int[] secondLineOrder) {
        Intrinsics.checkNotNullParameter(bannerStyle, "bannerStyle");
        Intrinsics.checkNotNullParameter(avatarStyle, "avatarStyle");
        Intrinsics.checkNotNullParameter(avatarLeftImgRes, "avatarLeftImgRes");
        Intrinsics.checkNotNullParameter(avatarRightImgRes, "avatarRightImgRes");
        Intrinsics.checkNotNullParameter(avatarIconImgRes, "avatarIconImgRes");
        Intrinsics.checkNotNullParameter(avatarSmallIconImgRes, "avatarSmallIconImgRes");
        Intrinsics.checkNotNullParameter(chatIcon, "chatIcon");
        Intrinsics.checkNotNullParameter(nameTagTextColor, "nameTagTextColor");
        Intrinsics.checkNotNullParameter(nameTagBgColor, "nameTagBgColor");
        Intrinsics.checkNotNullParameter(chatIcon2, "chatIcon2");
        Intrinsics.checkNotNullParameter(tailTextImg, "tailTextImg");
        Intrinsics.checkNotNullParameter(tailCoverImgRes, "tailCoverImgRes");
        Intrinsics.checkNotNullParameter(tailCircleLayerImgRes, "tailCircleLayerImgRes");
        Intrinsics.checkNotNullParameter(tailCircleLayerBgColorInt, "tailCircleLayerBgColorInt");
        Intrinsics.checkNotNullParameter(tailLeftImgRes, "tailLeftImgRes");
        Intrinsics.checkNotNullParameter(tailRightImgRes, "tailRightImgRes");
        Intrinsics.checkNotNullParameter(firstLineOrder, "firstLineOrder");
        Intrinsics.checkNotNullParameter(secondLineOrder, "secondLineOrder");
        this.pushMessage = innerPushMessage;
        this.bannerStyle = bannerStyle;
        this.avatarStyle = avatarStyle;
        this.avatarCustomView = view;
        this.avatarCustomML = d;
        this.avatarLeftImgRes = avatarLeftImgRes;
        this.avatarRightImgRes = avatarRightImgRes;
        this.avatarIconImgRes = avatarIconImgRes;
        this.avatarSmallIconImgRes = avatarSmallIconImgRes;
        this.avatarSmallIconPaintGreen = z;
        this.title = str;
        this.chatIcon = chatIcon;
        this.nameTag = str2;
        this.nameTagTextColor = nameTagTextColor;
        this.nameTagBgColor = nameTagBgColor;
        this.titleSecond = str3;
        this.chatIcon2 = chatIcon2;
        this.description = charSequence;
        this.descriptionFirst = charSequence2;
        this.descriptionIcon = str4;
        this.checkDescriptionEmoji = z2;
        this.tailText = charSequence3;
        this.tailTextImg = tailTextImg;
        this.emphasizedButton = z3;
        this.checkTailTextEmoji = z4;
        this.tailArrow = bool;
        this.tailCoverImgRes = tailCoverImgRes;
        this.tailCircleLayerImgRes = tailCircleLayerImgRes;
        this.tailCircleLayerBgColorInt = tailCircleLayerBgColorInt;
        this.tailLeftImgRes = tailLeftImgRes;
        this.tailRightImgRes = tailRightImgRes;
        this.rootViewClickListener = function0;
        this.closeListener = function1;
        this.action1Listener = function3;
        this.action2Listener = function02;
        this.mobParams = normativeBannerMobParams;
        this.firstLineOrder = firstLineOrder;
        this.secondLineOrder = secondLineOrder;
    }
}
