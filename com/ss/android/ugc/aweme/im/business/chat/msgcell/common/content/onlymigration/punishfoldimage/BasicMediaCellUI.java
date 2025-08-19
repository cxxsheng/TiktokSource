package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.punishfoldimage;

import X.AbstractC1714740uc9;
import X.C05I4;
import X.C0MGX;
import X.C0MS7;
import X.C0MXO;
import X.C0MXP;
import X.C1732430v4g;
import X.C1736770vBg;
import X.C1746200vQt;
import X.C1754270vdu;
import X.C408980Fu1;
import X.C575410Mam;
import X.InterfaceC1893170zFw;
import X.InterfaceC558320LoJ;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.View;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultChatRoomFlavorService;
import com.ss.android.ugc.aweme.awemepaas_adapt.IIMChatRoomFlavorService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImLongCoverRatioExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.media.utils.MediaHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS287S0300000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public abstract class BasicMediaCellUI<S extends C05I4> extends AbsCellUI<S> {
    public Message message;
    public SessionInfo sessionInfo;
    public final Lazy adapterController$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 356));
    public final Lazy recyclerView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 358));
    public final Lazy messageModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 357));

    public BaseControllerListener<ImageInfo> completeFrescoListener(BasicPunishFoldState data, boolean z) {
        Intrinsics.checkNotNullParameter(data, "data");
        return null;
    }

    public InterfaceC1893170zFw completeLightenListener(BasicPunishFoldState data, boolean z) {
        Intrinsics.checkNotNullParameter(data, "data");
        return null;
    }

    public abstract String generateCallerId();

    public abstract String getTAG();

    public final Message getMessage() {
        return this.message;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    public final AdapterController<Message> getAdapterController() {
        return (AdapterController) this.adapterController$delegate.getValue();
    }

    public final Context getContext() {
        Context context = getItemView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    public final AbstractC1714740uc9 getMessageModel() {
        return (AbstractC1714740uc9) this.messageModel$delegate.getValue();
    }

    public final RecyclerView getRecyclerView() {
        return (RecyclerView) this.recyclerView$delegate.getValue();
    }

    public final void setMessage(Message message) {
        this.message = message;
    }

    public final void setSessionInfo(SessionInfo sessionInfo) {
        this.sessionInfo = sessionInfo;
    }

    public final void bindSimplePicture(SmartImageView smartImageView, UrlModel urlModel) {
        if (smartImageView == null) {
            return;
        }
        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(smartImageView);
        frescoLoadParams.setUrlModel(urlModel);
        frescoLoadParams.setCallerId(generateCallerId());
        frescoLoadParams.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
        frescoLoadParams.setUseEncrypt(C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache());
        ImFrescoHelper.LJJIJIIJI(frescoLoadParams);
    }

    public UrlModel createUrlModel(BasicPunishFoldState item, String size) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(size, "size");
        Object content = item.getContent();
        if (content instanceof C0MXP) {
            return C0MGX.LJ(((C0MXP) content).getMediaCoverUrl(size), null);
        }
        return C0MGX.LJ(null, null);
    }

    public final void handlePicMessageClick(View view, BaseContent baseContent) {
        List<Message> listEmptyList;
        Intrinsics.checkNotNullParameter(view, "view");
        Message message = this.message;
        AdapterController<Message> adapterController = getAdapterController();
        if (adapterController == null || (listEmptyList = adapterController.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        AbstractC1714740uc9 messageModel = getMessageModel();
        SessionInfo sessionInfo = this.sessionInfo;
        boolean z = getItemView().getContext() instanceof FragmentActivity;
        getAdapterController();
        C1732430v4g.LJIIIIZZ(message, view, false, listEmptyList, messageModel, sessionInfo);
    }

    public final void handleStoryVideoMessageClick(View view, BaseContent baseContent) {
        List<Message> listEmptyList;
        Intrinsics.checkNotNullParameter(view, "view");
        Message message = this.message;
        AdapterController<Message> adapterController = getAdapterController();
        if (adapterController == null || (listEmptyList = adapterController.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        AbstractC1714740uc9 messageModel = getMessageModel();
        SessionInfo sessionInfo = this.sessionInfo;
        boolean z = getItemView().getContext() instanceof FragmentActivity;
        getAdapterController();
        C1732430v4g.LJIIJ(view, baseContent, message, view, false, listEmptyList, messageModel, sessionInfo);
    }

    public final <C extends BaseContent & C0MXO> void bindSimplePicture(SmartImageView smartImageView, C content) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (smartImageView == null) {
            return;
        }
        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(smartImageView);
        frescoLoadParams.setUrlModel(content.getMediaCoverUrl());
        frescoLoadParams.setCallerId(generateCallerId());
        frescoLoadParams.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
        frescoLoadParams.setUseEncrypt(C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache());
        ImFrescoHelper.LJJIJIIJI(frescoLoadParams);
    }

    public final void bindCracked(SmartImageView smartImageView, BasicPunishFoldState data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (smartImageView == null) {
            return;
        }
        Resources resources = smartImageView.getContext().getResources();
        smartImageView.getHierarchy().setBackgroundImage(ResourcesCompat.getDrawable(resources, R.color.BGInput, null));
        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(smartImageView);
        frescoLoadParams.LJJIJIIJIL = ScalingUtils.ScaleType.CENTER_INSIDE;
        frescoLoadParams.LJ = R.drawable.im_ic_rip_media;
        if (smartImageView.getLayoutParams().width > 0 && smartImageView.getLayoutParams().height > 0) {
            frescoLoadParams.LJI = smartImageView.getLayoutParams().height;
            frescoLoadParams.LJFF = smartImageView.getLayoutParams().width;
        } else {
            frescoLoadParams.LJI = resources.getDimensionPixelOffset(R.dimen.__res_0x7f070655);
            frescoLoadParams.LJFF = resources.getDimensionPixelOffset(R.dimen.__res_0x7f070656);
        }
        frescoLoadParams.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
        frescoLoadParams.setUseEncrypt(C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache());
        frescoLoadParams.setCallerId(generateCallerId());
        frescoLoadParams.setFrescoDisplayListener(completeFrescoListener$default(this, data, false, 2, null));
        ImFrescoHelper.loadFresco(frescoLoadParams);
    }

    public final void handleJumpDetailFeed(View view, String str, Bundle bundle) {
        List<Message> listEmptyList;
        Intrinsics.checkNotNullParameter(view, "view");
        Message message = this.message;
        AbstractC1714740uc9 messageModel = getMessageModel();
        SessionInfo sessionInfo = this.sessionInfo;
        AdapterController<Message> adapterController = getAdapterController();
        if (adapterController == null || (listEmptyList = adapterController.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        C1732430v4g.LJ(view, message, str, true, messageModel, sessionInfo, listEmptyList, bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <C extends com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent & X.C0MXP> void bindEncryptStaticPicture(com.bytedance.lighten.loader.SmartImageView r19, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.punishfoldimage.BasicPunishFoldState r20, C r21) {
        /*
            r18 = this;
            java.lang.String r0 = "data"
            r6 = r20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "content"
            r7 = r21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r5 = r19
            if (r5 != 0) goto L13
            return
        L13:
            r0 = r7
            X.0MXP r0 = (X.C0MXP) r0
            com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel r8 = r0.getMediaEncryptCoverUrl()
            int r1 = r7.getType()
            r0 = 2703(0xa8f, float:3.788E-42)
            r3 = 1
            r11 = 0
            r4 = r18
            if (r1 != r0) goto L64
            r0 = r7
            X.0MXO r0 = (X.C0MXO) r0
            com.ss.android.ugc.aweme.base.model.UrlModel r2 = r0.getMediaCoverUrl()
            if (r8 == 0) goto L62
            java.lang.String r0 = ""
            boolean r0 = r8.hasUrlList(r0)
            if (r0 != r3) goto L5e
            r1 = 1
        L38:
            java.lang.String r0 = "still"
            boolean r0 = r8.hasUrlList(r0)
            if (r0 != r3) goto L62
            if (r1 == 0) goto L62
            r9 = 1
        L43:
            java.lang.String r10 = "still"
            r12 = 0
            X.04B1 r13 = new X.04B1
            if (r2 == 0) goto L5b
            long r0 = r2.getSize()
        L4e:
            r13.<init>(r0)
            r16 = 1728(0x6c0, float:2.421E-42)
            r14 = r12
            r15 = r11
            r17 = r12
            doLoadEncryptPicture$default(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            return
        L5b:
            r0 = 0
            goto L4e
        L5e:
            r1 = 0
            if (r8 == 0) goto L62
            goto L38
        L62:
            r9 = 0
            goto L43
        L64:
            com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.opt.clarity.ClarityGear r2 = com.ss.android.ugc.aweme.im.sdk.utils.LongPictureLoadUtil.LJI(r7)
            if (r8 == 0) goto L8e
            r1 = r8
        L6b:
            java.lang.String r0 = r4.generateCallerId()
            com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.opt.clarity.ClarityGear r0 = X.C575400Mal.LIZ(r5, r2, r1, r0)
            java.lang.String r10 = r0.getSize()
            if (r8 == 0) goto L8c
            boolean r0 = r8.hasUrlList(r10)
            if (r0 != r3) goto L8c
            r9 = 1
        L80:
            r12 = 0
            r16 = 1984(0x7c0, float:2.78E-42)
            r13 = r12
            r14 = r12
            r15 = r11
            r17 = r12
            doLoadEncryptPicture$default(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            return
        L8c:
            r9 = 0
            goto L80
        L8e:
            X.0MSd r1 = new X.0MSd
            r1.<init>()
            goto L6b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.punishfoldimage.BasicMediaCellUI.bindEncryptStaticPicture(com.bytedance.lighten.loader.SmartImageView, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.punishfoldimage.BasicPunishFoldState, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent):void");
    }

    public final void handleJumpCloseFriendFeed(View view, String awemeId, String itemId, String str) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        IIMChatRoomFlavorService iIMChatRoomFlavorServiceLIZLLL = DefaultChatRoomFlavorService.LIZLLL();
        getMessageModel();
        AdapterController<Message> adapterController = getAdapterController();
        if (adapterController == null || adapterController.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY) == null) {
            CollectionsKt__CollectionsKt.emptyList();
        }
        iIMChatRoomFlavorServiceLIZLLL.LIZ(awemeId, null);
    }

    public static /* synthetic */ BaseControllerListener completeFrescoListener$default(BasicMediaCellUI basicMediaCellUI, BasicPunishFoldState basicPunishFoldState, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                z = false;
            }
            return basicMediaCellUI.completeFrescoListener(basicPunishFoldState, z);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: completeFrescoListener");
    }

    public static /* synthetic */ void handleJumpDetailFeed$default(BasicMediaCellUI basicMediaCellUI, View view, String str, Bundle bundle, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                bundle = null;
            }
            basicMediaCellUI.handleJumpDetailFeed(view, str, bundle);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleJumpDetailFeed");
    }

    public static /* synthetic */ void handleJumpCloseFriendFeed$default(BasicMediaCellUI basicMediaCellUI, View view, String str, String str2, String str3, int i, Object obj) {
        if (obj == null) {
            if ((i & 8) != 0) {
                str3 = null;
            }
            basicMediaCellUI.handleJumpCloseFriendFeed(view, str, str2, str3);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleJumpCloseFriendFeed");
    }

    private final <C extends BaseContent & C0MXO> void doLoadEncryptPicture(final SmartImageView smartImageView, final BasicPunishFoldState basicPunishFoldState, final C c, final EncryptUrlModel encryptUrlModel, boolean z, final String str, final boolean z2, final String str2, Drawable drawable, Drawable drawable2, boolean z3) {
        C1746200vQt c1746200vQt;
        Bitmap.Config config;
        List<C1746200vQt> listLJIIJJI;
        if (!z) {
            if (encryptUrlModel == null) {
                IMLog.LIZJ("encryptUrlModel null");
                smartImageView.setImageURI("");
                return;
            } else {
                encryptUrlModel.fetchUrlList(str, new InterfaceC558320LoJ() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.punishfoldimage.BasicMediaCellUI.doLoadEncryptPicture.1
                    @Override // X.InterfaceC558320LoJ
                    public final void onFailure(Throwable t2) {
                        Intrinsics.checkNotNullParameter(t2, "t");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Failed fetching url_list! oid = ");
                        sb.append(encryptUrlModel.getOid());
                        sb.append(", size: ");
                        sb.append(str);
                        IMLog.LIZJ(StringBuilderCache.release(sb));
                        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS287S0300000_13((BasicMediaCellUI) BasicMediaCellUI.this, basicPunishFoldState, (BasicPunishFoldState) smartImageView, (SmartImageView) 9));
                    }

                    @Override // X.InterfaceC558320LoJ
                    public final void LIZ(C408980Fu1 result) {
                        String uuid;
                        Intrinsics.checkNotNullParameter(result, "result");
                        Message message = BasicMediaCellUI.this.getMessage();
                        String uuid2 = null;
                        if (message != null) {
                            uuid = message.getUuid();
                        } else {
                            uuid = null;
                        }
                        Message message2 = basicPunishFoldState.getMessage();
                        if (message2 != null) {
                            uuid2 = message2.getUuid();
                        }
                        if (Intrinsics.areEqual(uuid, uuid2)) {
                            BasicMediaCellUI.doLoadEncryptPicture$default(BasicMediaCellUI.this, smartImageView, basicPunishFoldState, c, encryptUrlModel, true, str, z2, str2, null, null, true, CameraPositionConfigMaxFrameSize.DEFAULT, null);
                        } else {
                            IMLog.LIZJ("currentMessage has changed");
                        }
                        Message message3 = basicPunishFoldState.getMessage();
                        if (message3 != null) {
                            message3.updateContent(c);
                        }
                        Message message4 = basicPunishFoldState.getMessage();
                        UpdateMessageParam.LJIIIIZZ.getClass();
                        C1736770vBg.LJJIFFI(message4, UpdateMessageParam.LJIIJ);
                    }
                });
                return;
            }
        }
        smartImageView.getHierarchy().setOverlayImage(drawable);
        smartImageView.getHierarchy().setProgressBarImage(drawable2);
        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(smartImageView);
        frescoLoadParams.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
        frescoLoadParams.setUseEncrypt(C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache());
        frescoLoadParams.setUrlModel(createUrlModel(basicPunishFoldState, str));
        frescoLoadParams.setCallerId(generateCallerId());
        C0MS7 prePictureData = basicPunishFoldState.getPrePictureData();
        if (prePictureData != null && (listLJIIJJI = prePictureData.LJIIJJI()) != null) {
            c1746200vQt = (C1746200vQt) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIJJI);
        } else {
            c1746200vQt = null;
        }
        C c2 = c;
        float mediaCoverWidth = c2.getMediaCoverWidth();
        float mediaCoverHeight = c2.getMediaCoverHeight();
        if (mediaCoverWidth > 0.0f && mediaCoverHeight > 0.0f && !ImLongCoverRatioExperiment.LIZ(mediaCoverWidth, mediaCoverHeight)) {
            C575410Mam.LIZ(smartImageView, frescoLoadParams, c1746200vQt);
        }
        if (z2) {
            config = Bitmap.Config.ARGB_8888;
        } else {
            config = Bitmap.Config.RGB_565;
        }
        frescoLoadParams.setConfig(config);
        frescoLoadParams.LJJIIJ = new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), R.color.__res_0x7f060040));
        frescoLoadParams.setFrescoDisplayListener(completeFrescoListener(basicPunishFoldState, z2));
        frescoLoadParams.LJIIL = completeLightenListener(basicPunishFoldState, z2);
        frescoLoadParams.setAutoPlayAnimations(true);
        if (!TextUtils.isEmpty(str2)) {
            frescoLoadParams.setLowUrl(str2);
            if (!z3 && c1746200vQt != null) {
                ImFrescoHelper.LJIIIZ(c1746200vQt, smartImageView, frescoLoadParams, null, null, false);
                return;
            } else {
                ImFrescoHelper.loadFresco(frescoLoadParams);
                return;
            }
        }
        LruCache<String, String> lruCache = C0MGX.LIZ;
        Message msg = basicPunishFoldState.getMessage();
        Intrinsics.checkNotNull(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
        String strLIZ = C0MGX.LIZ(C0MGX.LIZLLL(c, msg, false));
        if (!TextUtils.isEmpty(strLIZ)) {
            frescoLoadParams.setLowUrl(strLIZ);
            MediaHelper.INSTANCE.getClass();
            if (MediaHelper.LIZIZ > 0 && MediaHelper.LIZJ > 0) {
                frescoLoadParams.LJIILL = MediaHelper.LIZIZ;
                frescoLoadParams.LJIILLIIL = MediaHelper.LIZJ;
            }
            if (!z3 && c1746200vQt != null) {
                ImFrescoHelper.LJIIIZ(c1746200vQt, smartImageView, frescoLoadParams, null, null, false);
                return;
            } else {
                ImFrescoHelper.loadFresco(frescoLoadParams);
                return;
            }
        }
        if (!z3 && c1746200vQt != null) {
            ImFrescoHelper.LJIIIZ(c1746200vQt, smartImageView, frescoLoadParams, null, null, true);
        } else {
            ImFrescoHelper.LJJIJIIJI(frescoLoadParams);
        }
    }

    public static /* synthetic */ void doLoadEncryptPicture$default(BasicMediaCellUI basicMediaCellUI, SmartImageView smartImageView, BasicPunishFoldState basicPunishFoldState, BaseContent baseContent, EncryptUrlModel encryptUrlModel, boolean z, String str, boolean z2, String str2, Drawable drawable, Drawable drawable2, boolean z3, int i, Object obj) {
        boolean z4 = z3;
        Drawable drawable3 = drawable;
        String str3 = str2;
        boolean z5 = z2;
        if (obj == null) {
            if ((i & 64) != 0) {
                z5 = false;
            }
            Drawable drawable4 = null;
            if ((i & 128) != 0) {
                str3 = null;
            }
            if ((i & 256) != 0) {
                drawable3 = null;
            }
            if ((i & 512) == 0) {
                drawable4 = drawable2;
            }
            if ((i & 1024) != 0) {
                z4 = false;
            }
            basicMediaCellUI.doLoadEncryptPicture(smartImageView, basicPunishFoldState, baseContent, encryptUrlModel, z, str, z5, str3, drawable3, drawable4, z4);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: doLoadEncryptPicture");
    }
}
