package com.ss.android.ugc.aweme.closefriends.notes.presenter;

import X.C0UTU;
import X.C1406900mbd;
import X.C1407050mbs;
import X.C1733260v61;
import X.C1752380var;
import X.C1838710xq6;
import X.C1848030y58;
import X.C20693215rT;
import X.C21629519e6;
import X.InterfaceC1733310v66;
import Y.AContinuationS59S0110000_19;
import Y.AObjectS166S0100000_29;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.closefriends.notes.NotesInfo;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.event.ImFastReplyDialogEvent;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.UIParams;
import com.ss.android.ugc.aweme.im.service.security.IIMSendMessageLinkService;
import com.ss.android.ugc.aweme.im.service.security.IMSendMessageLinkUtils;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.usercenter.model.NotesType;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes24.dex */
public final class MomentBubbleShowReplyPresenter {
    public final FragmentActivity LIZ;
    public final MutableLiveData<C0UTU> LIZIZ;
    public User LIZJ;
    public NotesInfo LIZLLL;
    public int LJ;
    public boolean LJFF;
    public volatile C0UTU LJI;
    public final AObjectS166S0100000_29 LJII;

    public final class MomentNotesShareCallback extends SimpleImShareCallback {
        public MomentNotesShareCallback() {
        }

        @Override // com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
        public void onShareFailed(SharePackage sharePackage) {
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            super.onShareFailed(sharePackage);
            C1407050mbs.LIZIZ.Jc("net");
        }

        @Override // com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
        public void onShareStart(SharePackage sharePackage, List<? extends IMContact> contractList) {
            Intrinsics.checkNotNullParameter(contractList, "contractList");
            super.onShareStart(sharePackage, contractList);
            IMContact iMContact = (IMContact) CollectionsKt___CollectionsKt.firstOrNull((List) contractList);
            if (iMContact == null) {
                return;
            }
            C1407050mbs.LIZIZ.Hc(iMContact);
        }
    }

    public MomentBubbleShowReplyPresenter(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        EventBusWrapper.safeRegisterOnCreate(this, activity);
        this.LIZIZ = new MutableLiveData<>(new C0UTU(null, null, 7));
        this.LJII = new AObjectS166S0100000_29(this, 88);
    }

    @Subscribe
    public final void onImFastReplyDialogEvent(ImFastReplyDialogEvent event) {
        String itemId;
        String itemId2;
        long jLongValue;
        String uid;
        int followStatus;
        int followerStatus;
        Long createTime;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZIZ;
        NotesInfo notesInfo = this.LIZLLL;
        String uid2 = null;
        if (notesInfo != null) {
            itemId = notesInfo.getItemId();
        } else {
            itemId = null;
        }
        if (!Intrinsics.areEqual(str, itemId)) {
            return;
        }
        boolean z = false;
        if (event.getShow()) {
            NotesInfo notesInfo2 = this.LIZLLL;
            if (notesInfo2 != null) {
                itemId2 = notesInfo2.getItemId();
            } else {
                itemId2 = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("show fast reply panel and report aweme read, aid = ");
            sb.append(itemId2);
            ALog.d("BubbleShowReplyPresenter", StringBuilderCache.release(sb));
            C1407050mbs c1407050mbs = C1407050mbs.LIZIZ;
            NotesInfo notesInfo3 = this.LIZLLL;
            if (notesInfo3 != null && (createTime = notesInfo3.getCreateTime()) != null) {
                jLongValue = createTime.longValue();
            } else {
                jLongValue = 0;
            }
            User user = this.LIZJ;
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            User user2 = this.LIZJ;
            if (user2 != null) {
                followStatus = user2.getFollowStatus();
            } else {
                followStatus = 0;
            }
            User user3 = this.LIZJ;
            if (user3 != null) {
                followerStatus = user3.getFollowerStatus();
            } else {
                followerStatus = 0;
            }
            c1407050mbs.yc(new C20693215rT(itemId2, jLongValue, uid, followStatus, followerStatus));
            User user4 = this.LIZJ;
            if (user4 != null) {
                uid2 = user4.getUid();
            }
            C0UTU value = this.LIZIZ.getValue();
            if (value != null && value.LIZ != null) {
                z = true;
            }
            c1407050mbs.Ec(Boolean.valueOf(z), uid2);
            return;
        }
        this.LJ = 0;
        this.LJFF = false;
        this.LIZLLL = null;
        this.LIZIZ.removeObserver(this.LJII);
    }

    public final void LIZIZ(final String str, boolean z) {
        int i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request detail/aweme and aid = ");
        sb.append(str);
        sb.append(", preload = ");
        sb.append(z);
        ALog.d("BubbleShowReplyPresenter", StringBuilderCache.release(sb));
        if ((str != null && str.length() == 0) || (i = this.LJ) >= 3) {
            return;
        }
        this.LJ = i + 1;
        Task.call(new Callable() { // from class: X.024P
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return DetailFeedManager.LIZLLL(str, "");
            }
        }, ThreadPoolHelper.getIOExecutor()).continueWith(new AContinuationS59S0110000_19(z, this, 0), Task.UI_THREAD_EXECUTOR);
    }

    public final void LIZ(C1406900mbd c1406900mbd, NotesInfo notesInfo) {
        String str;
        User user;
        String itemId;
        InterfaceC1733310v66 interfaceC1733310v66LJZL;
        String str2;
        Intrinsics.checkNotNullParameter(notesInfo, "notesInfo");
        Aweme aweme = null;
        if (c1406900mbd != null) {
            str = c1406900mbd.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, AccountProxyService.userService().getCurUserId())) {
            return;
        }
        if (c1406900mbd != null && (user = c1406900mbd.LIZIZ) != null) {
            this.LIZJ = user;
            this.LIZLLL = notesInfo;
            this.LIZIZ.observe(this.LIZ, this.LJII);
            NotesInfo notesInfo2 = this.LIZLLL;
            String str3 = c1406900mbd.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("click bubble from message tab and show fast reply panel, notesInfo's item = ");
            if (notesInfo2 != null) {
                itemId = notesInfo2.getItemId();
            } else {
                itemId = null;
            }
            sb.append(itemId);
            ALog.d("BubbleShowReplyPresenter", StringBuilderCache.release(sb));
            if (notesInfo2 != null) {
                IMUser iMUserFromUser = IMUser.Companion.fromUser(user);
                UIParams uIParamsLJIIIZ = IMInternalProxy.get().getFeedService().LJIIIZ(user);
                if (uIParamsLJIIIZ != null && (interfaceC1733310v66LJZL = IMInternalProxy.get().getShareService().LJZL(1)) != null) {
                    String str4 = "";
                    String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f112e7b, UserNameUtils.LIZIZ(user, ""));
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    uIParamsLJIIIZ.setEditHintStr(string);
                    UrlModel urlModel = new UrlModel();
                    urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(str3));
                    uIParamsLJIIIZ.setCoverUrlModel(urlModel);
                    C1752380var c1752380var = new C1752380var(interfaceC1733310v66LJZL, 1, 1);
                    Lazy lazy = IMSendMessageLinkUtils.LIZ;
                    String uid = user.getUid();
                    LinkScene scene = LinkScene.OUT_SHARE;
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    ((IIMSendMessageLinkService) IMSendMessageLinkUtils.LIZ.getValue()).LIZ(iMUserFromUser, uid, scene);
                    IMSendMessageLinkUtils.LIZ(iMUserFromUser, c1752380var, scene);
                    C0UTU value = this.LIZIZ.getValue();
                    if (value != null) {
                        aweme = value.LIZ;
                    }
                    C1848030y58 c1848030y58 = new C1848030y58(aweme, uIParamsLJIIIZ, c1752380var);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("enter_from", "notes_cell");
                    linkedHashMap.put("enter_method", "click_button");
                    linkedHashMap.put(PushMessageHelper.MESSAGE_TYPE, "ref_message");
                    Integer notesType = notesInfo2.getNotesType();
                    int value2 = NotesType.TYPE_AUDIO.getValue();
                    if (notesType != null && notesType.intValue() == value2) {
                        str2 = "voice";
                    } else {
                        str2 = "notes";
                    }
                    linkedHashMap.put("moment_type", str2);
                    linkedHashMap.put("to_mode", "0");
                    String string2 = Integer.valueOf(user.getFollowStatus()).toString();
                    if (string2 == null) {
                        string2 = "";
                    }
                    linkedHashMap.put("relation_tag", string2);
                    linkedHashMap.put("pic_frame", "square");
                    String itemId2 = notesInfo2.getItemId();
                    if (itemId2 == null) {
                        itemId2 = "";
                    }
                    linkedHashMap.put("last_group_id", itemId2);
                    linkedHashMap.put("content_source", "shoot");
                    c1848030y58.LJFF = linkedHashMap;
                    Bundle bundle = new Bundle();
                    FragmentBundleDataDelegateKt.put(bundle, "moment_notes_Info", notesInfo2);
                    bundle.putBoolean("is_moment_notes", true);
                    bundle.putBoolean("is_moment_notes_from_message_tab", true);
                    String itemId3 = notesInfo2.getItemId();
                    if (itemId3 != null) {
                        str4 = itemId3;
                    }
                    bundle.putString("moment_notes_item_id", str4);
                    c1848030y58.LJ = bundle;
                    if (C21629519e6.LJJJZ(c1848030y58.LIZ)) {
                        c1848030y58.LIZLLL = new C1733260v61(0, null, null, null, null, BrandService.INSTANCE.getString("{social_brand}"), null, 447);
                    } else if (C21629519e6.LJJIL(c1848030y58.LIZ)) {
                        if (!C21629519e6.LJIJJLI(c1848030y58.LIZ) && !C21629519e6.LJIJ(c1848030y58.LIZ)) {
                            BrandService brandService = BrandService.INSTANCE;
                            brandService.getClass();
                            c1848030y58.LIZLLL = new C1733260v61(0, null, null, null, null, brandService.getString("{social_brand}", BrandService.LIZIZ), null, 447);
                        } else {
                            c1848030y58.LIZLLL = new C1733260v61(0, null, null, null, null, "喊话", null, 447);
                        }
                    }
                    c1848030y58.LJII = this.LIZIZ;
                    c1848030y58.LJIIJJI = new C1838710xq6(0);
                    c1848030y58.LIZLLL.LIZ = 0;
                    IMProxy.get().getShareService().LJJLIIIJILLIZJL(this.LIZ, c1848030y58, iMUserFromUser, new MomentNotesShareCallback());
                    return;
                }
                return;
            }
            return;
        }
        UIUtils.displayToast(this.LIZ, R.string.__res_0x7f112cd4);
    }
}
