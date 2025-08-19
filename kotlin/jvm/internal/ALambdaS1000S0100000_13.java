package kotlin.jvm.internal;

import X.C0MG0;
import X.C0MG3;
import X.C0MIP;
import X.C0MOH;
import X.C1389640m9n;
import X.C552930Lfc;
import X.C552950Lfe;
import X.C552980Lfh;
import X.C553040Lfn;
import X.C553100Lft;
import X.C555440Ljf;
import X.C569720MFz;
import X.C576450McS;
import X.InterfaceC551120Lch;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.common.utils.UExKt;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.RefreshRecallHistoryComponent;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.abtest.IMWallpaperDialogFixSetting;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.ReadCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.ReadState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.officialidentityinfo.OfficialIdentityInfoCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.serviceidentityinfo.ServiceIdentityInfoCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.EmojiSireCell;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.NewShootTogetherSireCell;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.SireCellNewStyleWithTextAndIcon;
import com.ss.android.ugc.aweme.im.business.chatbgandbubble.bg.ChatBGSettingActivity;
import com.ss.android.ugc.aweme.im.business.chatbgandbubble.bg.EnterChatBGParams;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ChatThemeSettingViewModel;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ChatThemeWallpaperSettingDialogFragment;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperPreviewData;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperPreviewDialogFragment;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperSettingActivity;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperSettingDialogFragment;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.NewShootTogetherContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StyleInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.ShootTogetherHelper;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.group.model.ChatThemeBg;
import com.ss.android.ugc.aweme.im.sdk.utils.MediaViewSizeHelper;
import com.ss.android.ugc.aweme.im.service.experiment.ImFixAvatarDupSetting;
import com.ss.android.ugc.aweme.im.widget.MultiClipAvatarView;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.exview.ExTextView;
import com.vivo.push.BuildConfig;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.selects.SelectInstance;
import kotlinx.coroutines.sync.MutexImpl;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public class ALambdaS1000S0100000_13 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1000S0100000_13(C0MG3 c0mg3, int i) {
        super(3);
        this.$t = i;
        this.l0 = c0mg3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1000S0100000_13(C0MIP c0mip, int i) {
        super(3);
        this.$t = i;
        this.l0 = c0mip;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1000S0100000_13(C576450McS c576450McS, int i) {
        super(3);
        this.$t = i;
        this.l0 = c576450McS;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1000S0100000_13(ReadCellUI readCellUI, int i) {
        super(3);
        this.$t = i;
        this.l0 = readCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1000S0100000_13(NewShootTogetherSireCell newShootTogetherSireCell, int i) {
        super(3);
        this.$t = i;
        this.l0 = newShootTogetherSireCell;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1000S0100000_13(WallpaperSettingActivity wallpaperSettingActivity, int i) {
        super(3);
        this.$t = i;
        this.l0 = wallpaperSettingActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1000S0100000_13(WallpaperSettingDialogFragment wallpaperSettingDialogFragment, int i) {
        super(3);
        this.$t = i;
        this.l0 = wallpaperSettingDialogFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1000S0100000_13(MutexImpl mutexImpl, int i) {
        super(3);
        this.$t = i;
        this.l0 = mutexImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            case 5:
                return invoke$5(this, obj, obj2, obj3);
            case 6:
                return invoke$6(this, obj, obj2, obj3);
            case 7:
                return invoke$7(this, obj, obj2, obj3);
            case 8:
                return invoke$8(this, obj, obj2, obj3);
            case 9:
                return invoke$9(this, obj, obj2, obj3);
            case 10:
                return invoke$10(this, obj, obj2, obj3);
            case 11:
                return invoke$11(this, obj, obj2, obj3);
            case 12:
                return invoke$12(this, obj, obj2, obj3);
            case 13:
                return invoke$13(this, obj, obj2, obj3);
            case 14:
                return invoke$14(this, obj, obj2, obj3);
            case 15:
                return invoke$15(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1000S0100000_13(ChatThemeWallpaperSettingDialogFragment chatThemeWallpaperSettingDialogFragment, int i) {
        super(3);
        this.$t = i;
        this.l0 = chatThemeWallpaperSettingDialogFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1000S0100000_13(RefreshRecallHistoryComponent refreshRecallHistoryComponent, int i) {
        super(3);
        this.$t = i;
        this.l0 = refreshRecallHistoryComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1000S0100000_13(ChatBGSettingActivity chatBGSettingActivity, int i) {
        super(3);
        this.$t = i;
        this.l0 = chatBGSettingActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS1000S0100000_13(BufferedChannel bufferedChannel, BufferedChannel<E> bufferedChannel2) {
        super(3);
        this.$t = bufferedChannel2;
        this.l0 = bufferedChannel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1000S0100000_13(EmojiSireCell emojiSireCell, int i) {
        super(3);
        this.$t = i;
        this.l0 = emojiSireCell;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1000S0100000_13(OfficialIdentityInfoCellUI officialIdentityInfoCellUI, int i) {
        super(3);
        this.$t = i;
        this.l0 = officialIdentityInfoCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1000S0100000_13(ServiceIdentityInfoCellUI serviceIdentityInfoCellUI, int i) {
        super(3);
        this.$t = i;
        this.l0 = serviceIdentityInfoCellUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1000S0100000_13(C0MOH c0moh, int i) {
        super(3);
        this.$t = i;
        this.l0 = c0moh;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS1000S0100000_13 aLambdaS1000S0100000_13, Object obj, Object obj2, Object obj3) {
        return new ALambdaS236S0300000_13(obj3, (BufferedChannel) aLambdaS1000S0100000_13.l0, (SelectInstance) obj, (SelectInstance<?>) 32);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS1000S0100000_13 aLambdaS1000S0100000_13, Object obj, Object obj2, Object obj3) {
        return new ALambdaS486S0200000_13((MutexImpl) aLambdaS1000S0100000_13.l0, obj2, 131);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1000S0100000_13 aLambdaS1000S0100000_13, Object obj, Object obj2, Object obj3) {
        InterfaceC551120Lch param = (InterfaceC551120Lch) obj3;
        Intrinsics.checkNotNullParameter((C2FeedAbsFlow) obj2, "<unused var>");
        Intrinsics.checkNotNullParameter(param, "param");
        ((RefreshRecallHistoryComponent) aLambdaS1000S0100000_13.l0).j = param;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1000S0100000_13 aLambdaS1000S0100000_13, Object obj, Object obj2, Object obj3) {
        final Bitmap bitmap = (Bitmap) obj;
        final int iIntValue = ((Number) obj2).intValue();
        final ReadState oldState = (ReadState) obj3;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(oldState, "oldState");
        final ReadCellUI readCellUI = (ReadCellUI) aLambdaS1000S0100000_13.l0;
        MultiClipAvatarView multiClipAvatarView = readCellUI.multiClipAvatarView;
        if (multiClipAvatarView != null) {
            TimonTransmit.android_view_View_post(multiClipAvatarView, new Runnable() { // from class: X.0MCQ
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    MultiClipAvatarView multiClipAvatarView2;
                    Lazy lazy = ImFixAvatarDupSetting.LIZ;
                    if (((Boolean) ImFixAvatarDupSetting.LIZ.getValue()).booleanValue()) {
                        ReadState readState = (ReadState) readCellUI.getMState();
                        if (readState != null && readState.getMsgId() == oldState.getMsgId() && (multiClipAvatarView2 = readCellUI.multiClipAvatarView) != null) {
                            multiClipAvatarView2.LIZ(bitmap, Integer.valueOf(iIntValue));
                            return;
                        }
                        return;
                    }
                    MultiClipAvatarView multiClipAvatarView3 = readCellUI.multiClipAvatarView;
                    if (multiClipAvatarView3 == null) {
                        return;
                    }
                    multiClipAvatarView3.LIZ(bitmap, Integer.valueOf(iIntValue));
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS1000S0100000_13 aLambdaS1000S0100000_13, Object obj, Object obj2, Object obj3) {
        C553100Lft info = (C553100Lft) obj;
        Intrinsics.checkNotNullParameter(info, "info");
        WallpaperSettingActivity wallpaperSettingActivity = (WallpaperSettingActivity) aLambdaS1000S0100000_13.l0;
        WallpaperPreviewData wallpaperPreviewData = new WallpaperPreviewData();
        wallpaperPreviewData.setScene(2);
        wallpaperPreviewData.setUri(info.LIZLLL());
        wallpaperPreviewData.setUrl(info.LJ());
        wallpaperPreviewData.setUrlModel((EncryptUrlModel) obj2);
        String str = ((WallpaperSettingActivity) aLambdaS1000S0100000_13.l0).g;
        Intrinsics.checkNotNull(str);
        C553040Lfn.LIZ(wallpaperSettingActivity, wallpaperPreviewData, str, 1001, ((WallpaperSettingActivity) aLambdaS1000S0100000_13.l0).h);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS1000S0100000_13 aLambdaS1000S0100000_13, Object obj, Object obj2, Object obj3) {
        ((Number) obj).intValue();
        ((Number) obj2).intValue();
        ((Boolean) obj3).booleanValue();
        ((C576450McS) aLambdaS1000S0100000_13.l0).getClass();
        Integer numValueOf = Integer.valueOf(SireCellNewStyleWithTextAndIcon.LJJIFFI());
        ((C576450McS) aLambdaS1000S0100000_13.l0).getClass();
        return new Pair(numValueOf, Integer.valueOf(SireCellNewStyleWithTextAndIcon.LJJI()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS1000S0100000_13 aLambdaS1000S0100000_13, Object obj, Object obj2, Object obj3) {
        String strLIZLLL;
        String conversationId;
        C553100Lft info = (C553100Lft) obj;
        Integer num = (Integer) obj3;
        Intrinsics.checkNotNullParameter(info, "info");
        WallpaperPreviewData wallpaperPreviewData = new WallpaperPreviewData();
        wallpaperPreviewData.setScene(2);
        wallpaperPreviewData.setUri(info.LIZLLL());
        wallpaperPreviewData.setUrl(info.LJ());
        wallpaperPreviewData.setUrlModel((EncryptUrlModel) obj2);
        String strLIZLLL2 = info.LIZLLL();
        if (strLIZLLL2 != null && strLIZLLL2.length() != 0) {
            strLIZLLL = info.LIZLLL();
        } else {
            strLIZLLL = "default";
        }
        HashMap<String, String> mapY3 = ((ChatBGSettingActivity) aLambdaS1000S0100000_13.l0).Y3();
        mapY3.put("pic_key", strLIZLLL);
        mapY3.put("pic_rank", String.valueOf(num));
        ChatBGSettingActivity chatBGSettingActivity = (ChatBGSettingActivity) aLambdaS1000S0100000_13.l0;
        EnterChatBGParams enterChatBGParams = chatBGSettingActivity.e;
        if (enterChatBGParams != null) {
            conversationId = enterChatBGParams.getConversationId();
        } else {
            conversationId = null;
        }
        mapY3.put("page", "preview_page");
        C552930Lfc.LIZ(chatBGSettingActivity, conversationId, wallpaperPreviewData, mapY3);
        C552950Lfe.LIZ("curated_background", mapY3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS1000S0100000_13 aLambdaS1000S0100000_13, Object obj, Object obj2, Object obj3) {
        String strLJ;
        List<String> urlList;
        C553100Lft info = (C553100Lft) obj;
        EncryptUrlModel encryptUrlModel = (EncryptUrlModel) obj2;
        Intrinsics.checkNotNullParameter(info, "info");
        if (((ChatThemeWallpaperSettingDialogFragment) aLambdaS1000S0100000_13.l0).getActivity() != null) {
            ChatThemeWallpaperSettingDialogFragment chatThemeWallpaperSettingDialogFragment = (ChatThemeWallpaperSettingDialogFragment) aLambdaS1000S0100000_13.l0;
            if (StringExtKt.isNotNullOrEmpty(info.LJ())) {
                strLJ = info.LJ();
            } else if (encryptUrlModel != null && (urlList = encryptUrlModel.getUrlList()) != null) {
                strLJ = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
            } else {
                strLJ = null;
            }
            ChatThemeBg chatThemeBg = new ChatThemeBg(info.LIZIZ(), info.LIZJ(), info.LIZ(), strLJ);
            UrlModel urlModel = new UrlModel();
            urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(strLJ));
            chatThemeBg.setUrlModel(urlModel);
            ChatThemeSettingViewModel chatThemeViewModel = chatThemeWallpaperSettingDialogFragment.getChatThemeViewModel();
            if (chatThemeViewModel != null) {
                chatThemeViewModel.bl1(chatThemeBg);
            }
            chatThemeWallpaperSettingDialogFragment.dismissAllowingStateLoss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS1000S0100000_13 aLambdaS1000S0100000_13, Object obj, Object obj2, Object obj3) {
        Long l = (Long) obj;
        Integer num = (Integer) obj3;
        C0MOH c0moh = (C0MOH) aLambdaS1000S0100000_13.l0;
        c0moh.N4 = l;
        DuxImageView duxImageView = null;
        if (num == null) {
            DuxImageView duxImageView2 = c0moh.R4;
            if (duxImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("roleIv");
            } else {
                duxImageView = duxImageView2;
            }
            duxImageView.setVisibility(8);
        } else if (l != null && (l.longValue() == 23 || l.longValue() == 15)) {
            DuxImageView duxImageView3 = ((C0MOH) aLambdaS1000S0100000_13.l0).R4;
            if (duxImageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("roleIv");
                duxImageView3 = null;
            }
            duxImageView3.setBackground(ContextCompat.getDrawable(((C0MOH) aLambdaS1000S0100000_13.l0).itemView.getContext(), num.intValue()));
            DuxImageView duxImageView4 = ((C0MOH) aLambdaS1000S0100000_13.l0).R4;
            if (duxImageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("roleIv");
            } else {
                duxImageView = duxImageView4;
            }
            duxImageView.setVisibility(0);
        } else {
            DuxImageView duxImageView5 = ((C0MOH) aLambdaS1000S0100000_13.l0).R4;
            if (duxImageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("roleIv");
            } else {
                duxImageView = duxImageView5;
            }
            duxImageView.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS1000S0100000_13 aLambdaS1000S0100000_13, Object obj, Object obj2, Object obj3) {
        C553100Lft info = (C553100Lft) obj;
        EncryptUrlModel encryptUrlModel = (EncryptUrlModel) obj2;
        Intrinsics.checkNotNullParameter(info, "info");
        FragmentActivity activity = ((WallpaperSettingDialogFragment) aLambdaS1000S0100000_13.l0).getActivity();
        if (activity != null) {
            WallpaperSettingDialogFragment wallpaperSettingDialogFragment = (WallpaperSettingDialogFragment) aLambdaS1000S0100000_13.l0;
            C552980Lfh c552980Lfh = WallpaperPreviewDialogFragment.Companion;
            WallpaperPreviewData wallpaperPreviewData = new WallpaperPreviewData();
            wallpaperPreviewData.setScene(2);
            wallpaperPreviewData.setUri(info.LIZLLL());
            wallpaperPreviewData.setUrl(info.LJ());
            wallpaperPreviewData.setUrlModel(encryptUrlModel);
            String str = wallpaperSettingDialogFragment.conversationId;
            Intrinsics.checkNotNull(str);
            String str2 = wallpaperSettingDialogFragment.enterFrom;
            FragmentManager fragmentManager = wallpaperSettingDialogFragment.chatRoomFragmentManager;
            c552980Lfh.getClass();
            WallpaperPreviewDialogFragment wallpaperPreviewDialogFragmentLIZ = C552980Lfh.LIZ(wallpaperPreviewData, str, str2, fragmentManager);
            if (wallpaperPreviewDialogFragmentLIZ != null) {
                if (((Boolean) IMWallpaperDialogFixSetting.LIZ.getValue()).booleanValue()) {
                    FragmentManager supportFragmentManager = wallpaperSettingDialogFragment.chatRoomFragmentManager;
                    if (supportFragmentManager == null) {
                        supportFragmentManager = activity.getSupportFragmentManager();
                        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                    }
                    C1389640m9n.LIZ(supportFragmentManager, wallpaperPreviewDialogFragmentLIZ, "WallpaperSettingDialogFragment");
                } else {
                    FragmentManager supportFragmentManager2 = wallpaperSettingDialogFragment.chatRoomFragmentManager;
                    if (supportFragmentManager2 == null) {
                        supportFragmentManager2 = activity.getSupportFragmentManager();
                        Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "getSupportFragmentManager(...)");
                    }
                    wallpaperPreviewDialogFragmentLIZ.show(supportFragmentManager2, "WallpaperSettingDialogFragment");
                }
            }
        }
        ((WallpaperSettingDialogFragment) aLambdaS1000S0100000_13.l0).mobClickEvent("choose_photo");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS1000S0100000_13 aLambdaS1000S0100000_13, Object obj, Object obj2, Object obj3) {
        Integer num = (Integer) obj3;
        ((ServiceIdentityInfoCellUI) aLambdaS1000S0100000_13.l0).setRoleType((Long) obj);
        DuxImageView duxImageView = null;
        if (num == null) {
            DmtTextView dmtTextView = ((ServiceIdentityInfoCellUI) aLambdaS1000S0100000_13.l0).nameTv;
            if (dmtTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nameTv");
                dmtTextView = null;
            }
            dmtTextView.setPadding(0, 0, 0, 0);
            DuxImageView duxImageView2 = ((ServiceIdentityInfoCellUI) aLambdaS1000S0100000_13.l0).roleIv;
            if (duxImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("roleIv");
            } else {
                duxImageView = duxImageView2;
            }
            duxImageView.setVisibility(8);
        } else {
            Long roleType = ((ServiceIdentityInfoCellUI) aLambdaS1000S0100000_13.l0).getRoleType();
            if (roleType != null && (roleType.longValue() == 23 || roleType.longValue() == 15)) {
                DuxImageView duxImageView3 = ((ServiceIdentityInfoCellUI) aLambdaS1000S0100000_13.l0).roleIv;
                if (duxImageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("roleIv");
                    duxImageView3 = null;
                }
                duxImageView3.setBackground(ContextCompat.getDrawable(((ServiceIdentityInfoCellUI) aLambdaS1000S0100000_13.l0).getItemView().getContext(), num.intValue()));
                DmtTextView dmtTextView2 = ((ServiceIdentityInfoCellUI) aLambdaS1000S0100000_13.l0).nameTv;
                if (dmtTextView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nameTv");
                    dmtTextView2 = null;
                }
                dmtTextView2.setPadding(UExKt.LIZIZ(8), 0, 0, 0);
                DuxImageView duxImageView4 = ((ServiceIdentityInfoCellUI) aLambdaS1000S0100000_13.l0).roleIv;
                if (duxImageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("roleIv");
                } else {
                    duxImageView = duxImageView4;
                }
                duxImageView.setVisibility(0);
            } else {
                DmtTextView dmtTextView3 = ((ServiceIdentityInfoCellUI) aLambdaS1000S0100000_13.l0).nameTv;
                if (dmtTextView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nameTv");
                    dmtTextView3 = null;
                }
                dmtTextView3.setPadding(0, 0, 0, 0);
                DuxImageView duxImageView5 = ((ServiceIdentityInfoCellUI) aLambdaS1000S0100000_13.l0).roleIv;
                if (duxImageView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("roleIv");
                } else {
                    duxImageView = duxImageView5;
                }
                duxImageView.setVisibility(8);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS1000S0100000_13 aLambdaS1000S0100000_13, Object obj, Object obj2, Object obj3) {
        int iIntValue;
        String coverImageUrl;
        StyleInfo styleInfo;
        GenericDraweeHierarchy hierarchy;
        GenericDraweeHierarchy hierarchy2;
        Integer mixPhotosStatus;
        NewShootTogetherContent newShootTogetherContent = (NewShootTogetherContent) obj;
        ((Boolean) obj3).booleanValue();
        ShootTogetherHelper shootTogetherHelper = ShootTogetherHelper.LIZ;
        if (newShootTogetherContent != null && (mixPhotosStatus = newShootTogetherContent.getMixPhotosStatus()) != null) {
            iIntValue = mixPhotosStatus.intValue();
        } else {
            iIntValue = 0;
        }
        C569720MFz c569720MFzLIZJ = ShootTogetherHelper.LIZJ(iIntValue);
        UrlModel urlModelLIZIZ = C0MG0.LIZIZ(newShootTogetherContent);
        if (urlModelLIZIZ != null) {
            RemoteImageView remoteImageView = ((C0MG3) aLambdaS1000S0100000_13.l0).j;
            if (remoteImageView != null && (hierarchy2 = remoteImageView.getHierarchy()) != null) {
                ((C0MG3) aLambdaS1000S0100000_13.l0).getClass();
                hierarchy2.setRoundingParams(RoundingParams.fromCornersRadius(SireCellNewStyleWithTextAndIcon.LJJ()));
            }
            C555440Ljf c555440Ljf = new C555440Ljf(((C0MG3) aLambdaS1000S0100000_13.l0).j);
            c555440Ljf.LIZ("cause_ShootTogetherSireCellNewStyle");
            c555440Ljf.LIZ.setUrlModel(urlModelLIZIZ);
            int i = c569720MFzLIZJ.LIZIZ;
            c555440Ljf.LIZ.LJ = i;
            Drawable drawable = ContextCompat.getDrawable(((C0MG3) aLambdaS1000S0100000_13.l0).f, i);
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LJJIIZ = drawable;
            ImFrescoHelper.loadFresco(frescoLoadParams);
        } else {
            RemoteImageView remoteImageView2 = ((C0MG3) aLambdaS1000S0100000_13.l0).j;
            if (remoteImageView2 != null && (hierarchy = remoteImageView2.getHierarchy()) != null) {
                ((C0MG3) aLambdaS1000S0100000_13.l0).getClass();
                hierarchy.setRoundingParams(RoundingParams.fromCornersRadius(SireCellNewStyleWithTextAndIcon.LJJ()));
            }
            if (newShootTogetherContent != null && (styleInfo = newShootTogetherContent.getStyleInfo()) != null) {
                coverImageUrl = styleInfo.getCoverImageUrl();
            } else {
                coverImageUrl = null;
            }
            C555440Ljf c555440Ljf2 = new C555440Ljf(((C0MG3) aLambdaS1000S0100000_13.l0).j);
            c555440Ljf2.LIZ("cause_ShootTogetherSireCellNewStyle");
            FrescoLoadParams frescoLoadParams2 = c555440Ljf2.LIZ;
            frescoLoadParams2.LIZLLL = coverImageUrl;
            int i2 = c569720MFzLIZJ.LIZIZ;
            frescoLoadParams2.LJ = i2;
            Drawable drawable2 = ContextCompat.getDrawable(((C0MG3) aLambdaS1000S0100000_13.l0).f, i2);
            FrescoLoadParams frescoLoadParams3 = c555440Ljf2.LIZ;
            frescoLoadParams3.LJJIIZ = drawable2;
            ImFrescoHelper.loadFresco(frescoLoadParams3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1000S0100000_13 aLambdaS1000S0100000_13, Object obj, Object obj2, Object obj3) {
        Drawable drawable;
        Long l = (Long) obj;
        String str = (String) obj2;
        Integer num = (Integer) obj3;
        DuxImageView duxImageView = null;
        ExTextView exTextView = null;
        if (l != null && num != null) {
            ((OfficialIdentityInfoCellUI) aLambdaS1000S0100000_13.l0).setRoleType(l);
            ExTextView exTextView2 = ((OfficialIdentityInfoCellUI) aLambdaS1000S0100000_13.l0).roleTv;
            if (exTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("roleTv");
                exTextView2 = null;
            }
            exTextView2.setText(str);
            TextView textView = ((OfficialIdentityInfoCellUI) aLambdaS1000S0100000_13.l0).infoTv;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("infoTv");
                textView = null;
            }
            textView.setVisibility(8);
            if (l.longValue() == 23) {
                ExTextView exTextView3 = ((OfficialIdentityInfoCellUI) aLambdaS1000S0100000_13.l0).roleTv;
                if (exTextView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("roleTv");
                    exTextView3 = null;
                }
                exTextView3.setBackgroundResource(R.drawable.__res_0x7f080ba6);
                ExTextView exTextView4 = ((OfficialIdentityInfoCellUI) aLambdaS1000S0100000_13.l0).roleTv;
                if (exTextView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("roleTv");
                    exTextView4 = null;
                }
                exTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((OfficialIdentityInfoCellUI) aLambdaS1000S0100000_13.l0).getItemView().getContext(), R.color.__res_0x7f060103));
                drawable = ResUtilKt.getDrawable(num.intValue());
            } else if (l.longValue() == 15) {
                ExTextView exTextView5 = ((OfficialIdentityInfoCellUI) aLambdaS1000S0100000_13.l0).roleTv;
                if (exTextView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("roleTv");
                    exTextView5 = null;
                }
                exTextView5.setBackgroundResource(R.drawable.__res_0x7f080ba7);
                ExTextView exTextView6 = ((OfficialIdentityInfoCellUI) aLambdaS1000S0100000_13.l0).roleTv;
                if (exTextView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("roleTv");
                    exTextView6 = null;
                }
                exTextView6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((OfficialIdentityInfoCellUI) aLambdaS1000S0100000_13.l0).getItemView().getContext(), R.color.__res_0x7f0600f9));
                drawable = ResUtilKt.getDrawable(num.intValue());
            } else {
                drawable = null;
            }
            DuxImageView duxImageView2 = ((OfficialIdentityInfoCellUI) aLambdaS1000S0100000_13.l0).nameRoleIv;
            if (duxImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nameRoleIv");
                duxImageView2 = null;
            }
            duxImageView2.setBackground(drawable);
            if (drawable != null) {
                OfficialIdentityInfoCellUI officialIdentityInfoCellUI = (OfficialIdentityInfoCellUI) aLambdaS1000S0100000_13.l0;
                int iDp2px = UnitUtils.dp2px(12.0d);
                drawable.setBounds(0, 0, iDp2px, iDp2px);
                ExTextView exTextView7 = officialIdentityInfoCellUI.roleTv;
                if (exTextView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("roleTv");
                    exTextView7 = null;
                }
                exTextView7.setCompoundDrawables(drawable, null, null, null);
                Context context = officialIdentityInfoCellUI.getItemView().getContext();
                if (context != null) {
                    ExTextView exTextView8 = officialIdentityInfoCellUI.roleTv;
                    if (exTextView8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("roleTv");
                    } else {
                        exTextView = exTextView8;
                    }
                    exTextView.setCompoundDrawablePadding(DimensUtilKt.dp2Px(context, 5.0f));
                }
            }
        } else {
            ExTextView exTextView9 = ((OfficialIdentityInfoCellUI) aLambdaS1000S0100000_13.l0).roleTv;
            if (exTextView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("roleTv");
                exTextView9 = null;
            }
            exTextView9.setVisibility(8);
            TextView textView2 = ((OfficialIdentityInfoCellUI) aLambdaS1000S0100000_13.l0).infoTv;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("infoTv");
                textView2 = null;
            }
            textView2.setVisibility(8);
            DuxImageView duxImageView3 = ((OfficialIdentityInfoCellUI) aLambdaS1000S0100000_13.l0).nameRoleIv;
            if (duxImageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nameRoleIv");
            } else {
                duxImageView = duxImageView3;
            }
            duxImageView.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS1000S0100000_13 aLambdaS1000S0100000_13, Object obj, Object obj2, Object obj3) {
        float fCoerceAtMost;
        float fCoerceAtMost2;
        int type;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        if (((Boolean) obj3).booleanValue()) {
            ((EmojiSireCell) aLambdaS1000S0100000_13.l0).getClass();
            if (iIntValue > 0 && iIntValue2 > 0) {
                int i = EmojiSireCell.q;
                if (iIntValue <= i) {
                    return new Pair(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
                }
                float f = i;
                return new Pair(Integer.valueOf((int) (f + 0.5f)), Integer.valueOf((int) (((iIntValue2 / iIntValue) * f) + 0.5f)));
            }
            int i2 = EmojiSireCell.q;
            return new Pair(Integer.valueOf(i2), Integer.valueOf(i2));
        }
        EmojiSireCell emojiSireCell = (EmojiSireCell) aLambdaS1000S0100000_13.l0;
        emojiSireCell.getClass();
        if (iIntValue > 0 && iIntValue2 > 0) {
            float f2 = iIntValue2 / iIntValue;
            EmojiContent emojiContent = emojiSireCell.i;
            if (ABIMExperienceOptPart1.LIZJ() && emojiContent != null && (type = emojiContent.getType()) != 514 && type != 518) {
                switch (type) {
                    case BuildConfig.VERSION_CODE /* 504 */:
                    case 505:
                    case 506:
                    case 507:
                        break;
                    default:
                        Pair<Integer, Integer> pairLIZLLL = MediaViewSizeHelper.LIZLLL(emojiContent.getWidth(), emojiContent.getHeight());
                        return new Pair(Integer.valueOf((int) (pairLIZLLL.getSecond().doubleValue() * 0.8d)), Integer.valueOf((int) (pairLIZLLL.getFirst().doubleValue() * 0.8d)));
                }
            }
            if (iIntValue2 < iIntValue) {
                fCoerceAtMost2 = RangesKt___RangesKt.coerceAtMost(EmojiSireCell.o, UExKt.dp(iIntValue));
                fCoerceAtMost = f2 * fCoerceAtMost2;
            } else if (iIntValue2 > iIntValue) {
                float fCoerceAtMost3 = RangesKt___RangesKt.coerceAtMost(EmojiSireCell.p, UExKt.dp(iIntValue2));
                fCoerceAtMost2 = fCoerceAtMost3 / f2;
                fCoerceAtMost = fCoerceAtMost3;
            } else {
                fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(EmojiSireCell.p, UExKt.dp(iIntValue2));
                fCoerceAtMost2 = RangesKt___RangesKt.coerceAtMost(EmojiSireCell.o, UExKt.dp(iIntValue));
            }
            return new Pair(Integer.valueOf((int) (fCoerceAtMost2 + 0.5f)), Integer.valueOf((int) (fCoerceAtMost + 0.5f)));
        }
        int i3 = EmojiSireCell.o;
        return new Pair(Integer.valueOf(i3), Integer.valueOf(i3));
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$6(kotlin.jvm.internal.ALambdaS1000S0100000_13 r9, java.lang.Object r10, java.lang.Object r11, java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 335
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1000S0100000_13.invoke$6(kotlin.jvm.internal.ALambdaS1000S0100000_13, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS1000S0100000_13 aLambdaS1000S0100000_13, Object obj, Object obj2, Object obj3) {
        Drawable drawable;
        Long l = (Long) obj;
        String str = (String) obj2;
        Integer num = (Integer) obj3;
        DuxImageView duxImageView = null;
        ExTextView exTextView = null;
        if (l != null && num != null) {
            C0MIP c0mip = (C0MIP) aLambdaS1000S0100000_13.l0;
            c0mip.N4 = l;
            ExTextView exTextView2 = c0mip.S4;
            if (exTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("roleTv");
                exTextView2 = null;
            }
            exTextView2.setText(str);
            TextView textView = ((C0MIP) aLambdaS1000S0100000_13.l0).T4;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("infoTv");
                textView = null;
            }
            textView.setVisibility(8);
            if (l.longValue() == 23) {
                ExTextView exTextView3 = ((C0MIP) aLambdaS1000S0100000_13.l0).S4;
                if (exTextView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("roleTv");
                    exTextView3 = null;
                }
                exTextView3.setBackgroundResource(R.drawable.__res_0x7f080ba6);
                ExTextView exTextView4 = ((C0MIP) aLambdaS1000S0100000_13.l0).S4;
                if (exTextView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("roleTv");
                    exTextView4 = null;
                }
                exTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((C0MIP) aLambdaS1000S0100000_13.l0).itemView.getContext(), R.color.__res_0x7f060103));
                drawable = ResUtilKt.getDrawable(num.intValue());
            } else if (l.longValue() == 15) {
                ExTextView exTextView5 = ((C0MIP) aLambdaS1000S0100000_13.l0).S4;
                if (exTextView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("roleTv");
                    exTextView5 = null;
                }
                exTextView5.setBackgroundResource(R.drawable.__res_0x7f080ba7);
                ExTextView exTextView6 = ((C0MIP) aLambdaS1000S0100000_13.l0).S4;
                if (exTextView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("roleTv");
                    exTextView6 = null;
                }
                exTextView6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((C0MIP) aLambdaS1000S0100000_13.l0).itemView.getContext(), R.color.__res_0x7f0600f9));
                drawable = ResUtilKt.getDrawable(num.intValue());
            } else {
                drawable = null;
            }
            DuxImageView duxImageView2 = ((C0MIP) aLambdaS1000S0100000_13.l0).R4;
            if (duxImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nameRoleIv");
                duxImageView2 = null;
            }
            duxImageView2.setBackground(drawable);
            if (drawable != null) {
                C0MIP c0mip2 = (C0MIP) aLambdaS1000S0100000_13.l0;
                int iDp2px = UnitUtils.dp2px(12.0d);
                drawable.setBounds(0, 0, iDp2px, iDp2px);
                ExTextView exTextView7 = c0mip2.S4;
                if (exTextView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("roleTv");
                    exTextView7 = null;
                }
                exTextView7.setCompoundDrawables(drawable, null, null, null);
                Context context = c0mip2.itemView.getContext();
                if (context != null) {
                    ExTextView exTextView8 = c0mip2.S4;
                    if (exTextView8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("roleTv");
                    } else {
                        exTextView = exTextView8;
                    }
                    exTextView.setCompoundDrawablePadding(DimensUtilKt.dp2Px(context, 5.0f));
                }
            }
        } else {
            ExTextView exTextView9 = ((C0MIP) aLambdaS1000S0100000_13.l0).S4;
            if (exTextView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("roleTv");
                exTextView9 = null;
            }
            exTextView9.setVisibility(8);
            TextView textView2 = ((C0MIP) aLambdaS1000S0100000_13.l0).T4;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("infoTv");
                textView2 = null;
            }
            textView2.setVisibility(8);
            DuxImageView duxImageView3 = ((C0MIP) aLambdaS1000S0100000_13.l0).R4;
            if (duxImageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nameRoleIv");
            } else {
                duxImageView = duxImageView3;
            }
            duxImageView.setVisibility(8);
        }
        return Unit.INSTANCE;
    }
}
