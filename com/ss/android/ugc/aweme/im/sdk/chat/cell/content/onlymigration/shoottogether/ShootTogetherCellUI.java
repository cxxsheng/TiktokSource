package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.shoottogether;

import X.AbstractC1714740uc9;
import X.C05I4;
import X.C0FF8;
import X.C0MFG;
import X.C0MFH;
import X.C0MGX;
import X.C0MGZ;
import X.C0MK9;
import X.C0MXR;
import X.C0MZ8;
import X.C1732430v4g;
import X.C1754270vdu;
import X.C1853250yDY;
import X.C20456814uR;
import X.C555440Ljf;
import X.C569600MFn;
import X.C569610MFo;
import X.C569630MFq;
import X.C569720MFz;
import X.InterfaceC581950MlK;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.common.utils.UExKt;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CollaboratePhotosUserInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherImgInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StyleInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.ShootTogetherHelper;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.widget.AvatarCollectionLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS589S0200000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes6.dex */
public final class ShootTogetherCellUI extends AbsCellUI<ShootTogetherState> {
    public static final int COVER_HEIGHT;
    public static final int COVER_WIDTH;
    public static final C569630MFq Companion = new Object() { // from class: X.0MFq
    };
    public DuxTextView bottomTv;
    public ShootTogetherContent content;
    public AvatarCollectionLayout coverAvatarQueue;
    public DuxImageView coverDescArrowIv;
    public DuxTextView coverDescTv;
    public View coverMask;
    public DuxTextView coverTitleTv;
    public Message currentMessage;
    public boolean isBottomTvShown;
    public boolean isSelfMessage;
    public C0MK9 itemData;
    public FrameLayout mainContentView;
    public SmartImageView pictureIv;
    public DuxTextView shootTogetherBtn;
    public final Lazy messageModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 548));
    public final Lazy adapterController$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 547));
    public final int msgContentRoundedRadius = AppContextManager.INSTANCE.getApplicationContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070641);
    public HashSet<String> needUpdateAvatarUidSet = new HashSet<>();
    public final C0MZ8 alphaAnimTouchHandle = new C0MZ8();

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
    }

    private final AdapterController<Message> getAdapterController() {
        return (AdapterController) this.adapterController$delegate.getValue();
    }

    private final IMUser getMMine() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.y;
        }
        return null;
    }

    private final AbstractC1714740uc9 getMessageModel() {
        return (AbstractC1714740uc9) this.messageModel$delegate.getValue();
    }

    public final Message getCurrentMessage() {
        Message message = this.currentMessage;
        if (message != null) {
            return message;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
        return null;
    }

    private final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(ShootTogetherCellLogic.class);
        }
        return null;
    }

    private final void setCoverMaskVisible() {
        View view = this.coverMask;
        if (view != null) {
            view.setVisibility(0);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = COVER_HEIGHT;
                layoutParams.width = COVER_WIDTH;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0MFq] */
    static {
        ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
        COVER_WIDTH = eCDensityUtil.getDp(168);
        COVER_HEIGHT = eCDensityUtil.getDp(264);
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
    }

    private final UrlModel createUrlModel(EncryptUrlModel encryptUrlModel) {
        if (encryptUrlModel == null) {
            return null;
        }
        return C0MGX.LJ(EncryptUrlModel.convert(encryptUrlModel, "medium"), "");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        View contentView = getMHolderContext().getContentView();
        if (contentView != null) {
            initViewRefs(contentView);
        } else {
            initViewRefs(getItemView());
        }
    }

    private final void initViewRefs(View view) {
        this.pictureIv = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tc8);
        this.bottomTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b_2_res_0x7f0a1315);
        this.coverTitleTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fdf);
        this.coverDescTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fa9);
        this.coverDescArrowIv = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fa__res_0x7f0a26e3);
        this.coverAvatarQueue = (AvatarCollectionLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bfw);
        this.shootTogetherBtn = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x77);
        this.mainContentView = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ods);
        this.coverMask = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fcj);
    }

    public final void goToDetail(C0MK9 c0mk9) {
        C0MK9 c0mk92;
        List<Message> listEmptyList;
        if (this.mainContentView != null && !CommonExtKt.LJJJLL(getCurrentMessage()) && (c0mk92 = this.itemData) != null && c0mk92.LIZIZ != 0) {
            FrameLayout frameLayout = this.mainContentView;
            Message currentMessage = getCurrentMessage();
            String strValueOf = String.valueOf(getCurrentMessage().getMsgId());
            AbstractC1714740uc9 messageModel = getMessageModel();
            SessionInfo mSessionInfo = getMSessionInfo();
            AdapterController<Message> adapterController = getAdapterController();
            if (adapterController == null || (listEmptyList = adapterController.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY)) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            C1732430v4g.LJ(frameLayout, currentMessage, strValueOf, true, messageModel, mSessionInfo, listEmptyList, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onUserUpdate(C1853250yDY event) {
        ShootTogetherContent shootTogetherContent;
        List<CollaboratePhotosUserInfo> userInfo;
        Intrinsics.checkNotNullParameter(event, "event");
        AvatarCollectionLayout avatarCollectionLayout = this.coverAvatarQueue;
        if (avatarCollectionLayout != null && avatarCollectionLayout.getVisibility() == 0 && this.needUpdateAvatarUidSet.contains(event.LIZ)) {
            this.needUpdateAvatarUidSet.remove(event.LIZ);
            C0MK9 c0mk9 = this.itemData;
            ArrayList arrayList = null;
            if (c0mk9 != null && (shootTogetherContent = (ShootTogetherContent) c0mk9.LIZIZ) != null && (userInfo = shootTogetherContent.getUserInfo()) != null) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : userInfo) {
                    if (hashSet.add(((CollaboratePhotosUserInfo) obj).getUid())) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    CollaboratePhotosUserInfo collaboratePhotosUserInfo = (CollaboratePhotosUserInfo) it.next();
                    C0FF8 c0ff8 = new C0FF8();
                    c0ff8.LIZ.LIZ = String.valueOf(collaboratePhotosUserInfo.getUid());
                    c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
                    UserRequestParam userRequestParam = c0ff8.LIZ;
                    userRequestParam.LJ = "ShootTogetherViewHolder-onUserUpdate";
                    arrayList3.add(IMUserRepository.LJIILJJIL(userRequestParam, null));
                }
                arrayList = arrayList3;
            }
            bindCoverAvatarQueue(arrayList, COVER_WIDTH);
        }
    }

    private final void bindCoverComponentWhenExpire(ShootTogetherContent shootTogetherContent, boolean z) {
        bindCoverComponent(shootTogetherContent, 4, z);
    }

    private final boolean checkIfExpire(Message message, ShootTogetherContent shootTogetherContent) {
        if (message != null && shootTogetherContent != null) {
            ShootTogetherHelper shootTogetherHelper = ShootTogetherHelper.LIZ;
            if (!ShootTogetherHelper.LJIILJJIL(message)) {
                Integer mixPhotosStatus = shootTogetherContent.getMixPhotosStatus();
                if (mixPhotosStatus != null && mixPhotosStatus.intValue() == 4) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d19d4, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    private final void bindCoverAvatarQueue(List<? extends IMUser> list, int i) {
        Object objValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShootTogetherViewHolder, avatars.size=");
        if (list != null) {
            objValueOf = Integer.valueOf(list.size());
        } else {
            objValueOf = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        sb.append(objValueOf);
        ShootTogetherHelper.LJIILLIIL(StringBuilderCache.release(sb));
        if (list != null && !list.isEmpty()) {
            AvatarCollectionLayout avatarCollectionLayout = this.coverAvatarQueue;
            if (avatarCollectionLayout != null) {
                C569610MFo c569610MFo = new C569610MFo();
                c569610MFo.LIZ = UExKt.LIZIZ(36);
                c569610MFo.LIZIZ = UExKt.LIZIZ(29);
                c569610MFo.LIZJ = UExKt.LIZIZ(2);
                c569610MFo.LIZLLL = 4;
                c569610MFo.LJ = UExKt.LIZIZ(15);
                c569610MFo.LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF");
                c569610MFo.LJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#4D000000");
                avatarCollectionLayout.LIZ(list, c569610MFo);
                avatarCollectionLayout.setVisibility(0);
                return;
            }
            return;
        }
        AvatarCollectionLayout avatarCollectionLayout2 = this.coverAvatarQueue;
        if (avatarCollectionLayout2 != null) {
            avatarCollectionLayout2.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int bindBottomTips(ShootTogetherContent shootTogetherContent, C0MK9 c0mk9) {
        String mixPhotoWaitGenerateText;
        int i;
        String string;
        Long uid;
        DuxTextView duxTextView = this.bottomTv;
        if (duxTextView != null) {
            duxTextView.setVisibility(8);
        }
        this.isBottomTvShown = false;
        Integer mixPhotosStatus = shootTogetherContent.getMixPhotosStatus();
        if (mixPhotosStatus == null || mixPhotosStatus.intValue() != 3 || CommonExtKt.LJJJLL(c0mk9.LIZ)) {
            return 0;
        }
        ShootTogetherHelper shootTogetherHelper = ShootTogetherHelper.LIZ;
        boolean zLIZIZ = C20456814uR.LIZIZ(c0mk9.LIZ);
        ShootTogetherContent shootTogetherContent2 = (ShootTogetherContent) c0mk9.LIZIZ;
        if (shootTogetherContent2 != null) {
            mixPhotoWaitGenerateText = shootTogetherContent2.getMixPhotoWaitGenerateText();
        } else {
            mixPhotoWaitGenerateText = null;
        }
        String str = ShootTogetherHelper.LJ(3, mixPhotoWaitGenerateText, zLIZIZ).LIZJ;
        List<CollaboratePhotosUserInfo> userInfo = shootTogetherContent.getUserInfo();
        if (userInfo != null) {
            i = 0;
            for (CollaboratePhotosUserInfo collaboratePhotosUserInfo : userInfo) {
                if (collaboratePhotosUserInfo != null && (uid = collaboratePhotosUserInfo.getUid()) != null) {
                    string = uid.toString();
                } else {
                    string = null;
                }
                if (!TextUtils.isEmpty(string)) {
                    i++;
                }
            }
        } else {
            i = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShootTogetherViewHolder, collaborateCount=");
        sb.append(i);
        ShootTogetherHelper.LJIILLIIL(StringBuilderCache.release(sb));
        if (i > 0) {
            this.isBottomTvShown = true;
            DuxTextView duxTextView2 = this.bottomTv;
            if (duxTextView2 != null) {
                duxTextView2.setVisibility(0);
                duxTextView2.setText(str);
                ViewGroup.LayoutParams layoutParams = duxTextView2.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = ECDensityUtil.INSTANCE.getDp(40);
                    layoutParams.width = COVER_WIDTH;
                }
            }
        }
        return i;
    }

    private final void bindCover(ShootTogetherContent shootTogetherContent, C0MK9 c0mk9) {
        int iIntValue;
        ShootTogetherImgInfo shootTogetherImgInfo;
        ViewGroup.LayoutParams layoutParams;
        String str;
        ViewGroup.LayoutParams layoutParams2;
        DuxTextView duxTextView = this.coverTitleTv;
        if (duxTextView != null) {
            duxTextView.setVisibility(8);
        }
        DuxTextView duxTextView2 = this.coverDescTv;
        if (duxTextView2 != null) {
            duxTextView2.setVisibility(8);
        }
        DuxImageView duxImageView = this.coverDescArrowIv;
        if (duxImageView != null) {
            duxImageView.setVisibility(8);
        }
        AvatarCollectionLayout avatarCollectionLayout = this.coverAvatarQueue;
        if (avatarCollectionLayout != null) {
            avatarCollectionLayout.setVisibility(8);
        }
        DuxTextView duxTextView3 = this.shootTogetherBtn;
        if (duxTextView3 != null) {
            duxTextView3.setVisibility(8);
        }
        View view = this.coverMask;
        if (view != null) {
            view.setVisibility(8);
        }
        EncryptUrlModel url = null;
        if (CommonExtKt.LJJJLL(c0mk9.LIZ)) {
            Resources resources = AppContextManager.INSTANCE.getApplicationContext().getResources();
            ShootTogetherHelper.LJIILLIIL("ShootTogetherViewHolder, cracking img");
            FrameLayout frameLayout = this.mainContentView;
            if (frameLayout != null && (layoutParams2 = frameLayout.getLayoutParams()) != null) {
                layoutParams2.height = resources.getDimensionPixelOffset(R.dimen.__res_0x7f070653);
                layoutParams2.width = resources.getDimensionPixelOffset(R.dimen.__res_0x7f070654);
            }
            SmartImageView smartImageView = this.pictureIv;
            if (smartImageView != null) {
                GenericDraweeHierarchy hierarchy = smartImageView.getHierarchy();
                if (hierarchy != null) {
                    hierarchy.setBackgroundImage(ResourcesCompat.getDrawable(resources, R.color.BGInput, null));
                    hierarchy.setRoundingParams(RoundingParams.fromCornersRadius(resources.getDimension(R.dimen.__res_0x7f070641)));
                }
                ViewGroup.LayoutParams layoutParams3 = smartImageView.getLayoutParams();
                if (layoutParams3 != null) {
                    layoutParams3.height = resources.getDimensionPixelOffset(R.dimen.__res_0x7f070653);
                    layoutParams3.width = resources.getDimensionPixelOffset(R.dimen.__res_0x7f070654);
                }
                FrescoLoadParams frescoLoadParams = new FrescoLoadParams(smartImageView);
                frescoLoadParams.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
                frescoLoadParams.setUseEncrypt(C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache());
                frescoLoadParams.LJJIJIIJIL = ScalingUtils.ScaleType.CENTER;
                frescoLoadParams.LJ = R.drawable.im_ic_rip_media;
                frescoLoadParams.LJI = resources.getDimensionPixelOffset(R.dimen.__res_0x7f070653);
                frescoLoadParams.LJFF = resources.getDimensionPixelOffset(R.dimen.__res_0x7f070654);
                if (this.isSelfMessage) {
                    str = "IMShootTogetherSend";
                } else {
                    str = "IMShootTogetherRecv";
                }
                frescoLoadParams.setCallerId(str);
                ImFrescoHelper.loadFresco(frescoLoadParams);
                return;
            }
            return;
        }
        FrameLayout frameLayout2 = this.mainContentView;
        if (frameLayout2 != null && (layoutParams = frameLayout2.getLayoutParams()) != null) {
            layoutParams.height = COVER_HEIGHT;
            layoutParams.width = COVER_WIDTH;
        }
        SmartImageView smartImageView2 = this.pictureIv;
        if (smartImageView2 != null) {
            RoundingParams roundingParamsFromCornersRadius = RoundingParams.fromCornersRadius(this.msgContentRoundedRadius);
            GenericDraweeHierarchy hierarchy2 = smartImageView2.getHierarchy();
            if (hierarchy2 != null) {
                hierarchy2.setRoundingParams(roundingParamsFromCornersRadius);
                hierarchy2.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
            }
            ViewGroup.LayoutParams layoutParams4 = smartImageView2.getLayoutParams();
            if (layoutParams4 != null) {
                layoutParams4.height = COVER_HEIGHT;
                layoutParams4.width = COVER_WIDTH;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShootTogetherViewHolder, mixPhotosStatus=");
        sb.append(shootTogetherContent.getMixPhotosStatus());
        ShootTogetherHelper.LJIILLIIL(StringBuilderCache.release(sb));
        Integer mixPhotosStatus = shootTogetherContent.getMixPhotosStatus();
        int iIntValue2 = 0;
        if (mixPhotosStatus == null) {
            return;
        }
        if (mixPhotosStatus.intValue() == 3) {
            DuxTextView duxTextView4 = this.bottomTv;
            if (duxTextView4 != null) {
                duxTextView4.setVisibility(8);
            }
            SmartImageView smartImageView3 = this.pictureIv;
            if (smartImageView3 != null) {
                float f = this.msgContentRoundedRadius;
                float f2 = 5 + f;
                RoundingParams roundingParamsFromCornersRadii = RoundingParams.fromCornersRadii(f, f, f2, f2);
                GenericDraweeHierarchy hierarchy3 = smartImageView3.getHierarchy();
                if (hierarchy3 != null) {
                    hierarchy3.setRoundingParams(roundingParamsFromCornersRadii);
                }
                smartImageView3.setActualImageResource(R.drawable.im_greet_placeholder);
            }
            C555440Ljf c555440Ljf = new C555440Ljf(this.pictureIv);
            c555440Ljf.LIZ("cause_ShootTogetherViewHolder");
            List<ShootTogetherImgInfo> mixedImages = shootTogetherContent.getMixedImages();
            if (mixedImages != null) {
                if (mixedImages.size() > 0) {
                    shootTogetherImgInfo = mixedImages.get(0);
                } else {
                    shootTogetherImgInfo = null;
                }
                ShootTogetherImgInfo shootTogetherImgInfo2 = shootTogetherImgInfo;
                if (shootTogetherImgInfo2 != null) {
                    url = shootTogetherImgInfo2.getUrl();
                }
            }
            c555440Ljf.LIZ.setUrlModel(createUrlModel(url));
            int i = COVER_HEIGHT;
            FrescoLoadParams frescoLoadParams2 = c555440Ljf.LIZ;
            frescoLoadParams2.LJI = i;
            frescoLoadParams2.LJFF = COVER_WIDTH;
            ImFrescoHelper.loadFresco(frescoLoadParams2);
            Rect rect = new Rect();
            SmartImageView smartImageView4 = this.pictureIv;
            if (smartImageView4 == null || !smartImageView4.getGlobalVisibleRect(rect)) {
                return;
            }
            String conversationId = c0mk9.LIZ.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            ShootTogetherHelper.LJIJ(Long.valueOf(c0mk9.LIZ.getMsgId()), conversationId);
            return;
        }
        if (mixPhotosStatus.intValue() == 0) {
            if (checkIfExpire(c0mk9.LIZ, shootTogetherContent)) {
                bindCoverComponentWhenExpire(shootTogetherContent, C20456814uR.LIZIZ(c0mk9.LIZ));
                return;
            }
            Integer mixPhotosStatus2 = shootTogetherContent.getMixPhotosStatus();
            if (mixPhotosStatus2 != null) {
                iIntValue2 = mixPhotosStatus2.intValue();
            }
            bindCoverComponent(shootTogetherContent, iIntValue2, C20456814uR.LIZIZ(c0mk9.LIZ));
            return;
        }
        if (mixPhotosStatus.intValue() == 1) {
            Integer mixPhotosStatus3 = shootTogetherContent.getMixPhotosStatus();
            if (mixPhotosStatus3 != null) {
                iIntValue2 = mixPhotosStatus3.intValue();
            }
            bindCoverComponent(shootTogetherContent, iIntValue2, C20456814uR.LIZIZ(c0mk9.LIZ));
            return;
        }
        if (mixPhotosStatus.intValue() == 2) {
            Integer mixPhotosStatus4 = shootTogetherContent.getMixPhotosStatus();
            if (mixPhotosStatus4 != null) {
                iIntValue = mixPhotosStatus4.intValue();
            } else {
                iIntValue = 0;
            }
            bindCoverComponent(shootTogetherContent, iIntValue, C20456814uR.LIZIZ(c0mk9.LIZ));
            DuxImageView duxImageView2 = this.coverDescArrowIv;
            if (duxImageView2 == null) {
                return;
            }
            duxImageView2.setVisibility(0);
            return;
        }
        if (mixPhotosStatus.intValue() != 4) {
            return;
        }
        bindCoverComponentWhenExpire(shootTogetherContent, C20456814uR.LIZIZ(c0mk9.LIZ));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((ShootTogetherState) c05i4, i, (List<? extends Object>) list);
    }

    private final void bindCoverComponent(ShootTogetherContent shootTogetherContent, int i, boolean z) {
        String mixPhotoWaitGenerateText;
        Object playProgressNumerator;
        String strLJIILIIL;
        String strLJIILJJIL;
        String title;
        String strLJIILL;
        StyleInfo styleInfo;
        String backImageUrl;
        StyleInfo styleInfo2;
        Integer playProgressDenominator;
        ShootTogetherHelper shootTogetherHelper = ShootTogetherHelper.LIZ;
        ArrayList arrayList = null;
        if (shootTogetherContent != null) {
            mixPhotoWaitGenerateText = shootTogetherContent.getMixPhotoWaitGenerateText();
        } else {
            mixPhotoWaitGenerateText = null;
        }
        C569600MFn c569600MFnLJ = ShootTogetherHelper.LJ(i, mixPhotoWaitGenerateText, z);
        String strReplace$default = StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(c569600MFnLJ.LIZIZ, "{0}", "%s", false, 4, (Object) null), "{1}", "%s", false, 4, (Object) null);
        Object[] objArr = new Object[2];
        Object obj = "0";
        if (shootTogetherContent == null || (playProgressNumerator = shootTogetherContent.getPlayProgressNumerator()) == null) {
            playProgressNumerator = "0";
        }
        objArr[0] = playProgressNumerator;
        if (shootTogetherContent != null && (playProgressDenominator = shootTogetherContent.getPlayProgressDenominator()) != null) {
            obj = playProgressDenominator;
        }
        objArr[1] = obj;
        String str = String.format(strReplace$default, Arrays.copyOf(objArr, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        SmartImageView smartImageView = this.pictureIv;
        if (smartImageView != null) {
            C569720MFz c569720MFzLIZJ = ShootTogetherHelper.LIZJ(i);
            C555440Ljf c555440Ljf = new C555440Ljf(smartImageView);
            c555440Ljf.LIZ("cause_ShootTogetherViewHolder");
            int i2 = COVER_HEIGHT;
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LJI = i2;
            frescoLoadParams.LJFF = COVER_WIDTH;
            if (shootTogetherContent == null || (styleInfo2 = shootTogetherContent.getStyleInfo()) == null || (backImageUrl = styleInfo2.getBackImageUrl()) == null) {
                backImageUrl = c569720MFzLIZJ.LIZ;
            }
            FrescoLoadParams frescoLoadParams2 = c555440Ljf.LIZ;
            frescoLoadParams2.LIZLLL = backImageUrl;
            frescoLoadParams2.LJ = c569720MFzLIZJ.LIZIZ;
            Drawable drawable = ContextCompat.getDrawable(getItemView().getContext(), c569720MFzLIZJ.LIZIZ);
            FrescoLoadParams frescoLoadParams3 = c555440Ljf.LIZ;
            frescoLoadParams3.LJJIIZ = drawable;
            ImFrescoHelper.loadFresco(frescoLoadParams3);
        }
        DuxTextView duxTextView = this.coverTitleTv;
        if (duxTextView != null) {
            duxTextView.setVisibility(0);
            if (shootTogetherContent == null || (styleInfo = shootTogetherContent.getStyleInfo()) == null || (title = styleInfo.getTitle()) == null) {
                title = c569600MFnLJ.LIZ;
            }
            duxTextView.setText(title);
            C0MGZ c0mgzLJFF = ShootTogetherHelper.LJFF();
            if (c0mgzLJFF == null || (strLJIILL = c0mgzLJFF.LJIILL()) == null) {
                strLJIILL = "#E6FFFFFF";
            }
            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLJIILL));
        }
        if (i == 0 || i == 2) {
            DuxTextView duxTextView2 = this.shootTogetherBtn;
            if (duxTextView2 != null) {
                duxTextView2.setVisibility(0);
            }
            DuxTextView duxTextView3 = this.shootTogetherBtn;
            if (duxTextView3 != null) {
                C0MGZ c0mgzLJFF2 = ShootTogetherHelper.LJFF();
                if (c0mgzLJFF2 == null || (strLJIILIIL = c0mgzLJFF2.LJIILIIL()) == null) {
                    strLJIILIIL = "去合照";
                }
                duxTextView3.setText(strLJIILIIL);
            }
        }
        if (shootTogetherContent != null) {
            DuxTextView duxTextView4 = this.coverDescTv;
            if (duxTextView4 != null) {
                duxTextView4.setVisibility(0);
                duxTextView4.setText(str);
                C0MGZ c0mgzLJFF3 = ShootTogetherHelper.LJFF();
                if (c0mgzLJFF3 == null || (strLJIILJJIL = c0mgzLJFF3.LJIILJJIL()) == null) {
                    strLJIILJJIL = "#FFFFFFFF";
                }
                duxTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLJIILJJIL));
            }
            List<CollaboratePhotosUserInfo> userInfo = shootTogetherContent.getUserInfo();
            if (userInfo != null) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : userInfo) {
                    if (hashSet.add(((CollaboratePhotosUserInfo) obj2).getUid())) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    CollaboratePhotosUserInfo collaboratePhotosUserInfo = (CollaboratePhotosUserInfo) it.next();
                    C0FF8 c0ff8 = new C0FF8();
                    c0ff8.LIZ.LIZ = String.valueOf(collaboratePhotosUserInfo.getUid());
                    UserRequestParam userRequestParam = c0ff8.LIZ;
                    userRequestParam.LJ = "shootTogetherVH";
                    userRequestParam.LJIIIIZZ = true;
                    IMUser iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(userRequestParam, null);
                    if (iMUserLJIILJJIL == null) {
                        this.needUpdateAvatarUidSet.add(String.valueOf(collaboratePhotosUserInfo.getUid()));
                    }
                    arrayList3.add(iMUserLJIILJJIL);
                }
                arrayList = arrayList3;
            }
            bindCoverAvatarQueue(arrayList, COVER_WIDTH);
        }
    }

    public void onBindState(ShootTogetherState state, int i, List<? extends Object> payloads) {
        C0MXR<?> c0mxr;
        C0MK9 c0mk9;
        Long lValueOf;
        C0MXR<?> c0mxr2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        C0MXR<?> c0mxr3 = null;
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        if (c0mxr instanceof C0MK9) {
            c0mk9 = (C0MK9) c0mxr;
        } else {
            c0mk9 = null;
        }
        this.itemData = c0mk9;
        Message msg$im_douyin_only_impl_release = state.getMsg$im_douyin_only_impl_release();
        Intrinsics.checkNotNull(msg$im_douyin_only_impl_release);
        setCurrentMessage(msg$im_douyin_only_impl_release);
        this.content = state.getContent$im_douyin_only_impl_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShootTogetherViewHolder, msgId=");
        Message currentMessage = getCurrentMessage();
        if (currentMessage != null) {
            lValueOf = Long.valueOf(currentMessage.getMsgId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        ShootTogetherHelper.LJIILLIIL(StringBuilderCache.release(sb));
        this.needUpdateAvatarUidSet.clear();
        ShootTogetherContent shootTogetherContent = this.content;
        if (shootTogetherContent != null) {
            CellInteract cellInteractLIZ2 = getMHolderContext().LIZ();
            if (cellInteractLIZ2 != null) {
                c0mxr2 = cellInteractLIZ2.b;
            } else {
                c0mxr2 = null;
            }
            Intrinsics.checkNotNull(c0mxr2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.card.ShootTogetherData");
            bindCover(shootTogetherContent, (C0MK9) c0mxr2);
            CellInteract cellInteractLIZ3 = getMHolderContext().LIZ();
            if (cellInteractLIZ3 != null) {
                c0mxr3 = cellInteractLIZ3.b;
            }
            Intrinsics.checkNotNull(c0mxr3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.card.ShootTogetherData");
            bindBottomTips(shootTogetherContent, (C0MK9) c0mxr3);
            getMHolderContext().LIZIZ(this.alphaAnimTouchHandle);
            FrameLayout frameLayout = this.mainContentView;
            if (frameLayout != null) {
                Integer mixPhotosStatus = shootTogetherContent.getMixPhotosStatus();
                if (mixPhotosStatus != null) {
                    if (mixPhotosStatus.intValue() == 3) {
                        InterfaceC581950MlK mHolderContext = getMHolderContext();
                        C0MFG c0mfg = C0MFH.m1;
                        ALambdaS589S0200000_13 aLambdaS589S0200000_13 = new ALambdaS589S0200000_13(this, frameLayout, 10);
                        c0mfg.getClass();
                        mHolderContext.LIZLLL(C0MFG.LIZ(aLambdaS589S0200000_13));
                        return;
                    }
                    if (mixPhotosStatus.intValue() == 0) {
                        InterfaceC581950MlK mHolderContext2 = getMHolderContext();
                        C0MFG c0mfg2 = C0MFH.m1;
                        ALambdaS589S0200000_13 aLambdaS589S0200000_132 = new ALambdaS589S0200000_13(this, frameLayout, 11);
                        c0mfg2.getClass();
                        mHolderContext2.LIZLLL(C0MFG.LIZ(aLambdaS589S0200000_132));
                        return;
                    }
                    if (mixPhotosStatus.intValue() == 2) {
                        InterfaceC581950MlK mHolderContext3 = getMHolderContext();
                        C0MFG c0mfg3 = C0MFH.m1;
                        ALambdaS589S0200000_13 aLambdaS589S0200000_133 = new ALambdaS589S0200000_13(this, frameLayout, 12);
                        c0mfg3.getClass();
                        mHolderContext3.LIZLLL(C0MFG.LIZ(aLambdaS589S0200000_133));
                        return;
                    }
                }
                InterfaceC581950MlK mHolderContext4 = getMHolderContext();
                C0MFG c0mfg4 = C0MFH.m1;
                ALambdaS950S0100000_13 aLambdaS950S0100000_13 = new ALambdaS950S0100000_13(this, 64);
                c0mfg4.getClass();
                mHolderContext4.LIZLLL(C0MFG.LIZ(aLambdaS950S0100000_13));
            }
        }
    }

    public final void invokeClickListener(Message message, ShootTogetherContent shootTogetherContent, View view, Function0<Unit> function0) {
        Integer mixPhotosStatus;
        ShootTogetherHelper shootTogetherHelper = ShootTogetherHelper.LIZ;
        if (shootTogetherContent != null) {
            mixPhotosStatus = shootTogetherContent.getMixPhotosStatus();
        } else {
            mixPhotosStatus = null;
        }
        if (shootTogetherHelper.LIZ(message, mixPhotosStatus)) {
            SessionInfo mSessionInfo = getMSessionInfo();
            if (mSessionInfo != null && mSessionInfo.isThreadRoot()) {
                return;
            }
            function0.invoke();
        }
    }
}
