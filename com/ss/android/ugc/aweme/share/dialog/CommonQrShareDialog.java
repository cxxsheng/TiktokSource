package com.ss.android.ugc.aweme.share.dialog;

import O.O;
import X.C022I;
import X.C1027220cjF;
import X.C1084620eDp;
import X.C1427905be;
import X.C20678615p7;
import X.C20695015rl;
import X.C20695515rq;
import X.C20701515so;
import X.InterfaceC1093660eSP;
import X.InterfaceC1094210eTI;
import X.InterfaceC1427605bb;
import X.InterfaceC1883700z0f;
import X.InterfaceC20695315ro;
import X.InterfaceC20696215rx;
import Y.ACallableS70S0300000_42;
import Y.AContinuationS320S0200000_42;
import Y.AObjectS520S0100000_42;
import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.OnPermissionResult;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.image.ImageInfo;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.AnimatedImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.metrics.QrCodeSaveEvent;
import com.ss.android.ugc.aweme.pad_impl.business.ug.PadBusinessUGServiceImpl;
import com.ss.android.ugc.aweme.sharer.ext.SaveLocalChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.large_font_mode_api.scale.NoZoomStrategy;
import com.ss.ugc.aweme.large_font_mode_api.scale.ViewZoomApiKt;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class CommonQrShareDialog extends BaseQRCodeShareDialog {
    public boolean isSaving;
    public TextView mAuthor;
    public AnimatedImageView mAvatar;
    public TextView mAwemeLiveRoomCount;
    public TextView mAwemeNumber;
    public int mBgDrawable;
    public final Activity mContext;
    public String mCoverRatioString;
    public final String mEnterMethod;
    public final C20695015rl mInfo;
    public TextView mLiveChannelInviteTip;
    public String mLiveCoverUrl;
    public DmtTextView mLiveStatus;
    public ViewGroup mNameContainer;
    public InterfaceC20695315ro mOnShareCallback;
    public C20701515so mQrCodePresenter;
    public C20695515rq mQrShareViewHolder;
    public String mShareChannel;
    public final SharePackage mSharePackage;
    public int mShareType;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$bindView$3() {
        hideLoading();
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public String getShareChannel() {
        return this.mShareChannel;
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public int getShareType() {
        return this.mShareType;
    }

    public CommonQrShareDialog(Activity activity, C20695015rl c20695015rl, int i, String str) {
        this(activity, c20695015rl, i, str, (SharePackage) null);
    }

    private boolean isPoiShareScene() {
        C20695015rl c20695015rl = this.mInfo;
        if (c20695015rl != null) {
            int i = c20695015rl.LIZ;
            if (i == 7 || i == 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    private boolean isVsDialog() {
        if (this.mInfo.LIZ == 35) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public void bindBaseView() {
        if (!isLandscapeType()) {
            super.bindBaseView();
        } else {
            bindBaseLandscapeView();
        }
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public void doAnimate() {
        if (!isLandscapeType()) {
            super.doAnimate();
        } else {
            doAnimateLandscape();
        }
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public int getResId() {
        if (isLiveShareType()) {
            return R.layout.__res_0x7f0d3344;
        }
        return R.layout.__res_0x7f0d3345;
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public boolean showSingleShare() {
        return !TextUtils.isEmpty(this.mShareChannel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isLiveShareType() {
        C20695015rl c20695015rl = this.mInfo;
        if (c20695015rl != null) {
            int i = c20695015rl.LIZ;
            if (i == 5 || i == 31 || i == 35 || i == 36) {
                return true;
            }
            return false;
        }
        return false;
    }

    private void doAnimateLandscape() {
        findViewById(R.id.u_u_res_0x7f0a8b9d).animate().translationX(0.0f).setDuration(200L).start();
        this.mShareContent.animate().translationX(0.0f).setDuration(200L).start();
    }

    private Map<String, Object> genLiveMetaParam() {
        HashMap map = new HashMap();
        extractParams("anchor_sec_uid", map);
        extractParams("episode_stage", map);
        extractParams("room_id", map);
        extractParams("from_request_id", map);
        extractParams("im_channel_invite_id", map);
        extractParams("camera_id", map);
        extractParams("match_id", map);
        extractParams("camera_type", map);
        extractParams("share_platform", map);
        extractParams("live_common_share_params", map);
        return map;
    }

    private boolean isLandscapeType() {
        if (!C1084620eDp.LIZ(this.mContext)) {
            return false;
        }
        if (!isVsDialog() && !PadBusinessUGServiceImpl.LIZLLL().LIZIZ(new AObjectS520S0100000_42(this, 0))) {
            return false;
        }
        return true;
    }

    private void bindBaseLandscapeView() {
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.x16);
        View viewFindViewById = findViewById(R.id.u_u_res_0x7f0a8b9d);
        C1427905be c1427905be = new C1427905be(new InterfaceC1427605bb() { // from class: X.15rr
            @Override // X.InterfaceC1427605bb
            public final void LIZ(InterfaceC1094210eTI interfaceC1094210eTI) {
            }

            @Override // X.InterfaceC1427605bb
            public final void onChannelClicked(InterfaceC1094210eTI interfaceC1094210eTI) {
                if (this.a.canSave()) {
                    this.a.clickShare(null, interfaceC1094210eTI);
                } else {
                    DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f1172f8, 1).show();
                }
            }
        });
        List<InterfaceC1094210eTI> data = shareChannels();
        Intrinsics.checkNotNullParameter(data, "data");
        c1427905be.b = data;
        c1427905be.notifyDataSetChanged();
        int size = data.size();
        if (size >= 4) {
            size = 4;
        } else if (size == 0) {
            size = 1;
        }
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.mContext, size);
        recyclerView.setAdapter(c1427905be);
        recyclerView.setLayoutManager(gridLayoutManager);
        viewFindViewById.setTranslationX(UIUtils.dip2Px(this.mContext, 391.0f));
    }

    private String getShareEventName() {
        int i = this.mInfo.LIZ;
        if (i != 2) {
            if (i != 3) {
                if (i != 7) {
                    if (i != 17) {
                        if (i != 23) {
                            if (i != 35) {
                                if (i != 50) {
                                    if (i != 71) {
                                        return "";
                                    }
                                    return "share_template";
                                }
                                return "share_emoji_resource";
                            }
                            if (String.valueOf(1).equals(this.mInfo.LJFF.get("episode_stage"))) {
                                return "vs_livesdk_qr_code_save";
                            }
                            return "vs_video_qr_code_save";
                        }
                        return "share_tag";
                    }
                    return "share_prop";
                }
                return "share_poi";
            }
            return "share_music";
        }
        return "share_tag";
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public void getQRCode() {
        Map<String, Object> mapGenLiveMetaParam = genLiveMetaParam();
        if (this.mSharePackage != null) {
            mapGenLiveMetaParam.putAll(C1027220cjF.LIZIZ().getShareService().LIZ(this.mSharePackage.getExtras().getString("ecom_share_track_params", ""), this.mSharePackage.getItemType()));
        }
        if (isPoiShareScene()) {
            appendPoiMetaParams(mapGenLiveMetaParam);
        }
        if (!isLiveShareType() && !isPoiShareScene()) {
            C20701515so c20701515so = this.mQrCodePresenter;
            C20695015rl c20695015rl = this.mInfo;
            ((C20678615p7) c20701515so.a).LIZIZ(c20695015rl.LIZ, 0, c20695015rl.LIZIZ, null);
            return;
        }
        C20701515so c20701515so2 = this.mQrCodePresenter;
        C20695015rl c20695015rl2 = this.mInfo;
        ((C20678615p7) c20701515so2.a).LIZIZ(c20695015rl2.LIZ, 0, c20695015rl2.LIZIZ, C022I.LIZIZ(mapGenLiveMetaParam));
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public void initUI() {
        this.mQrCodePresenter = new C20701515so(new C20678615p7(), this);
        AnimatedImageView animatedImageView = (AnimatedImageView) findViewById(R.id.k92);
        this.mAvatar = animatedImageView;
        animatedImageView.setDrawingCacheEnabled(true);
        this.mAuthor = (TextView) findViewById(R.id._1qa_res_0x7f0ab453);
        TextView textView = (TextView) findViewById(R.id._2_i_res_0x7f0abdf6);
        this.mAwemeNumber = textView;
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.TextReverse3));
        this.mQrImage = (ImageView) findViewById(R.id.ll8);
        this.mAwemeLiveRoomCount = (TextView) findViewById(R.id._2_d_res_0x7f0abdf1);
        this.mQrShareViewHolder = initQrShareHolder(this.mContext, this.mShareContainer, this.mInfo);
        this.mNameContainer = (ViewGroup) findViewById(R.id.o85);
        this.mLiveStatus = (DmtTextView) findViewById(R.id._2l7_res_0x7f0ab9f6);
        this.mLiveChannelInviteTip = (TextView) findViewById(R.id._2ib_res_0x7f0ab95b);
        int i = this.mBgDrawable;
        if (i != 0) {
            this.mRoot.setBackgroundResource(i);
        }
        if (this.mCoverRatioString != null) {
            ViewGroup.LayoutParams layoutParams = this.mAvatar.getLayoutParams();
            if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                ((ConstraintLayout.LayoutParams) layoutParams).dimensionRatio = this.mCoverRatioString;
            }
        }
        ViewZoomApiKt.LIZIZ(this.mRoot, NoZoomStrategy.NO_VIEW_ZOOM);
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public void bindView() throws Resources.NotFoundException {
        this.mAuthor.setText(this.mInfo.LIZJ);
        this.mAwemeNumber.setText(this.mInfo.LIZLLL);
        if (this.mInfo.LIZ == 35) {
            this.mLiveStatus.setVisibility(8);
        }
        boolean z = !TextUtils.isEmpty(this.mInfo.LJFF.get("im_channel_invite_id"));
        if (z) {
            TextView textView = this.mLiveChannelInviteTip;
            if (textView != null) {
                textView.setVisibility(0);
            }
        } else {
            TextView textView2 = this.mLiveChannelInviteTip;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
        }
        if (isLiveShareType()) {
            this.mAvatar.setImageLoadFinishListener(new InterfaceC1883700z0f() { // from class: X.15ru
                @Override // X.InterfaceC1883700z0f
                public final /* synthetic */ void LIZ(ImageInfo imageInfo) {
                }

                @Override // X.InterfaceC1883700z0f
                public final void onLoadFinish() {
                    this.LIZ.lambda$bindView$3();
                }
            });
            String str = this.mInfo.LJFF.get("room_member_count");
            String str2 = this.mInfo.LJFF.get("room_title");
            FrescoHelper.bindImage((RemoteImageView) this.mAvatar, this.mInfo.LJFF.get("video_cover"));
            if (z) {
                this.mAwemeLiveRoomCount.setVisibility(8);
                this.mAwemeNumber.setVisibility(8);
            } else {
                TextView textView3 = this.mAwemeLiveRoomCount;
                if (textView3 != null) {
                    textView3.setVisibility(8);
                    this.mAwemeLiveRoomCount.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.TextReverse3));
                    int i = this.mInfo.LIZ;
                    if (i == 5) {
                        if (!TextUtils.isEmpty(str)) {
                            this.mAwemeLiveRoomCount.setText(str);
                            this.mAwemeLiveRoomCount.setVisibility(0);
                        }
                    } else if (i == 31) {
                        this.mAwemeLiveRoomCount.setText(R.string.__res_0x7f118109);
                        Drawable drawable = this.mContext.getResources().getDrawable(R.drawable.__res_0x7f085931);
                        drawable.setBounds(0, 0, (int) UIUtils.dip2Px(this.mContext, 12.0f), (int) UIUtils.dip2Px(this.mContext, 12.0f));
                        this.mAwemeLiveRoomCount.setCompoundDrawablePadding((int) UIUtils.dip2Px(this.mContext, 4.0f));
                        this.mAwemeLiveRoomCount.setCompoundDrawables(drawable, null, null, null);
                        this.mAwemeLiveRoomCount.setVisibility(0);
                        this.mAwemeLiveRoomCount.setGravity(16);
                        this.mAwemeLiveRoomCount.setIncludeFontPadding(false);
                    }
                }
                if (this.mAwemeNumber != null) {
                    if (!TextUtils.isEmpty(str2)) {
                        this.mAwemeNumber.setText(str2);
                    } else {
                        this.mAwemeNumber.setText(R.string.__res_0x7f11818a);
                    }
                    if (this.mInfo.LIZ == 31) {
                        this.mAwemeNumber.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.mContext.getResources(), R.color.__res_0x7f0618f8));
                    }
                }
            }
            if (this.mInfo.LIZ == 31) {
                UIUtils.updateLayoutMargin(this.mAwemeNumber, -3, -3, -3, (int) UIUtils.dip2Px(this.mContext, 8.0f));
                UIUtils.updateLayoutMargin(this.mNameContainer, -3, -3, -3, 0);
            }
            if (this.mInfo.LIZ == 36) {
                this.mLiveStatus.setText(R.string.__res_0x7f1180c5);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindView finish, isLiveShareType:");
        sb.append(isLiveShareType());
        CrashlyticsWrapper.log(4, "BaseQRCodeShareDialog", StringBuilderCache.release(sb));
        C20695515rq c20695515rq = this.mQrShareViewHolder;
        C20695015rl c20695015rl = this.mInfo;
        c20695515rq.LJIIIIZZ = c20695015rl;
        c20695515rq.LJ.setText(c20695015rl.LIZJ);
        c20695515rq.LIZLLL.setText(c20695515rq.LJIIIIZZ.LIZLLL);
        if (c20695515rq.LJIIIIZZ.LIZ == 35) {
            c20695515rq.LJIIIZ.setVisibility(8);
        }
        c20695515rq.LJI.setDrawingCacheEnabled(true);
        c20695515rq.LIZJ.setDrawingCacheEnabled(true);
        boolean z2 = !TextUtils.isEmpty(c20695515rq.LJIIIIZZ.LJFF.get("im_channel_invite_id"));
        if (z2) {
            TextView textView4 = c20695515rq.LJIIJ;
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
        } else {
            TextView textView5 = c20695515rq.LJIIJ;
            if (textView5 != null) {
                textView5.setVisibility(8);
            }
        }
        if (c20695515rq.LIZ() && c20695515rq.LIZIZ != null) {
            String str3 = c20695515rq.LJIIIIZZ.LJFF.get("room_member_count");
            String str4 = c20695515rq.LJIIIIZZ.LJFF.get("room_title");
            if (z2) {
                c20695515rq.LJFF.setVisibility(8);
                c20695515rq.LIZLLL.setVisibility(8);
            } else {
                TextView textView6 = c20695515rq.LJFF;
                if (textView6 != null) {
                    textView6.setVisibility(8);
                    c20695515rq.LJFF.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c20695515rq.LIZIZ.getResources(), R.color.TextReverse3));
                    int i2 = c20695515rq.LJIIIIZZ.LIZ;
                    if (i2 == 5) {
                        if (!TextUtils.isEmpty(str3)) {
                            c20695515rq.LJFF.setText(str3);
                            c20695515rq.LJFF.setVisibility(0);
                        }
                    } else if (i2 == 31) {
                        c20695515rq.LJFF.setText(R.string.__res_0x7f118109);
                        Drawable drawable2 = c20695515rq.LIZIZ.getResources().getDrawable(R.drawable.__res_0x7f085931);
                        drawable2.setBounds(0, 0, 30, 30);
                        c20695515rq.LJFF.setCompoundDrawablePadding(10);
                        c20695515rq.LJFF.setCompoundDrawables(drawable2, null, null, null);
                        c20695515rq.LJFF.setVisibility(0);
                        c20695515rq.LJFF.setGravity(16);
                        c20695515rq.LJFF.setIncludeFontPadding(false);
                    }
                }
                if (c20695515rq.LIZLLL != null) {
                    if (!TextUtils.isEmpty(str4)) {
                        c20695515rq.LIZLLL.setText(str4);
                    } else {
                        c20695515rq.LIZLLL.setText(R.string.__res_0x7f11818a);
                    }
                    if (c20695515rq.LJIIIIZZ.LIZ == 31) {
                        c20695515rq.LIZLLL.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c20695515rq.LIZIZ.getResources(), R.color.__res_0x7f0618f8));
                    }
                }
            }
            if (c20695515rq.LJIIIIZZ.LIZ == 31) {
                UIUtils.updateLayoutMargin(c20695515rq.LIZLLL, -3, -3, -3, 20);
                UIUtils.updateLayoutMargin(c20695515rq.LJII, -3, -3, -3, 0);
            }
        }
    }

    public CommonQrShareDialog setShareCallback(InterfaceC20695315ro interfaceC20695315ro) {
        this.mOnShareCallback = interfaceC20695315ro;
        return this;
    }

    private void appendPoiMetaParams(Map<String, Object> map) {
        if (isPoiShareScene() && this.mSharePackage != null) {
            extractParams("life_share_ext", map);
        }
    }

    public String generateQrImageLocalPath(C20695015rl c20695015rl) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("share_card_");
        sb.append(c20695015rl.LIZ);
        sb.append("_");
        sb.append(c20695015rl.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public void onQRImageLoadSuccess(Bitmap bitmap) {
        super.onQRImageLoadSuccess(bitmap);
        ImageView imageView = this.mQrShareViewHolder.LIZJ;
        if (imageView != null) {
            imageView.setImageBitmap(bitmap);
        }
        System.currentTimeMillis();
        hideLoading();
    }

    public void saveShareImg2Gallery(final InterfaceC1094210eTI interfaceC1094210eTI) {
        if (canSave() && !this.isSaving && isShowing()) {
            this.isSaving = true;
            saveShareImg(interfaceC1094210eTI, new InterfaceC20696215rx() { // from class: X.15rv
                @Override // X.InterfaceC20696215rx
                public final void LIZ(String str) {
                    this.LIZ.lambda$saveShareImg2Gallery$0(interfaceC1094210eTI, str);
                }
            });
        }
    }

    private HashMap<String, String> getVsCommonEventParams(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        HashMap<String, String> map = (HashMap) GsonProtectorUtils.fromJson(GsonUtil.getGson(), str, new TypeToken<HashMap<String, String>>() { // from class: X.08BC
        }.getType());
        if (map == null) {
            map = new HashMap<>();
        }
        map.put("is_vs", ProfileManager.VERSION);
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Void lambda$saveShareImg$2(InterfaceC20696215rx interfaceC20696215rx, Task task) {
        interfaceC20696215rx.LIZ((String) task.getResult());
        this.isSaving = false;
        return null;
    }

    private void extractParams(String str, Map<String, Object> map) {
        HashMap<String, String> map2;
        String str2;
        C20695015rl c20695015rl = this.mInfo;
        if (c20695015rl != null && (map2 = c20695015rl.LJFF) != null && (str2 = map2.get(str)) != null) {
            map.put(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$clickShare$4(final InterfaceC1094210eTI interfaceC1094210eTI, final String str) {
        this.isSaving = false;
        if (str != null && UGFileUtilsKt.checkFileExists(str)) {
            Activity activity = this.mContext;
            UGPermissionsCert.LIZ.getClass();
            UGFileUtilsKt.doWithStoragePermission(activity, UGPermissionsCert.LJIIJ, new OnPermissionResult() { // from class: X.15rs
                @Override // com.bytedance.android.ug.OnPermissionResult
                public final void onSuccess() {
                    this.LIZJ.shareImage(interfaceC1094210eTI, str);
                    this.LIZJ.dismiss();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$saveShareImg2Gallery$0(InterfaceC1094210eTI interfaceC1094210eTI, String str) {
        if (!TextUtils.isEmpty(str) && UGFileUtilsKt.checkFileExists(str)) {
            saveToChannel(str, interfaceC1094210eTI.key(), interfaceC1094210eTI.label());
        } else {
            this.isSaving = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: saveQrToImg, reason: merged with bridge method [inline-methods] */
    public String lambda$saveShareImg$1(InterfaceC1094210eTI interfaceC1094210eTI, Bitmap bitmap) {
        String strKey = interfaceC1094210eTI.key();
        if (interfaceC1094210eTI instanceof SaveLocalChannel) {
            strKey = LiveAudienceAvatarConfig.DEFAULT;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonQrShareDialog save Qr to img, platform: ");
        sb.append(strKey);
        CrashlyticsWrapper.log(4, "BaseQRCodeShareDialog", StringBuilderCache.release(sb));
        QrCodeSaveEvent qrCodeSaveEvent = new QrCodeSaveEvent();
        qrCodeSaveEvent.LJIJJ = this.mInfo.LJ;
        qrCodeSaveEvent.LJIJJLI = strKey;
        qrCodeSaveEvent.LJIL = "shaped";
        qrCodeSaveEvent.LJJ = this.mEnterMethod;
        qrCodeSaveEvent.post();
        return saveImageToFile(generateQrImageLocalPath(this.mInfo), bitmap);
    }

    public CommonQrShareDialog(Activity activity, C20695015rl c20695015rl) {
        this(activity, c20695015rl, 0, "click_qr_code", "h,1:1", null);
    }

    public void saveShareImg(InterfaceC1094210eTI interfaceC1094210eTI, InterfaceC20696215rx interfaceC20696215rx) {
        AnimatedImageView animatedImageView;
        if (isLiveShareType()) {
            C20695515rq c20695515rq = this.mQrShareViewHolder;
            Bitmap drawingCache = this.mAvatar.getDrawingCache();
            AnimatedImageView animatedImageView2 = c20695515rq.LJI;
            if (animatedImageView2 != null) {
                animatedImageView2.setImageBitmap(drawingCache);
            }
            System.currentTimeMillis();
        }
        C20695515rq c20695515rq2 = this.mQrShareViewHolder;
        c20695515rq2.getClass();
        try {
            if (c20695515rq2.LIZ() && (animatedImageView = c20695515rq2.LJI) != null && animatedImageView.getDrawable() != null) {
                c20695515rq2.LJI.getDrawable().setVisible(true, false);
            }
            c20695515rq2.LIZ.measure(View.MeasureSpec.makeMeasureSpec(750, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
            View view = c20695515rq2.LIZ;
            view.layout(0, 0, view.getMeasuredWidth(), c20695515rq2.LIZ.getMeasuredHeight());
            View view2 = c20695515rq2.LIZ;
            try {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(view2.getWidth(), view2.getHeight(), Bitmap.Config.ARGB_8888);
                view2.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
                if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null) {
                    Task.callInBackground(new ACallableS70S0300000_42(interfaceC1094210eTI, this, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, 3)).continueWith(new AContinuationS320S0200000_42(this, interfaceC20696215rx, 6), Task.UI_THREAD_EXECUTOR);
                    return;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.di.com185", "capv", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                ExceptionMonitor.ensureNotReachHere(e);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sha.di.com185", "gcav", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            ExceptionMonitor.ensureNotReachHere(th);
        }
        this.isSaving = false;
        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f1172f8, 1).show();
        ExceptionMonitor.ensureNotReachHere("build bitmap is null");
        interfaceC20696215rx.LIZ(null);
        CrashlyticsWrapper.log(4, "BaseQRCodeShareDialog", "CommonQrShareDialog save img, bitmap is null");
    }

    @Override // com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog
    public void clickShare(View view, final InterfaceC1094210eTI interfaceC1094210eTI) {
        SharePackage sharePackage;
        if (this.mSharePackage != null) {
            C1027220cjF.LIZIZ().getShareService().LJIIIIZZ(this.mSharePackage.getExtras().getString("ecom_share_track_params"), this.mSharePackage.getItemType(), interfaceC1094210eTI.key(), "qr_code", this.mInfo.LJ, null);
        }
        if (showSingleShare()) {
            if (!this.isSaving && isShowing()) {
                this.isSaving = true;
                saveShareImg(interfaceC1094210eTI, new InterfaceC20696215rx() { // from class: X.15rw
                    @Override // X.InterfaceC20696215rx
                    public final void LIZ(String str) {
                        this.LIZ.lambda$clickShare$4(interfaceC1094210eTI, str);
                    }
                });
            } else {
                return;
            }
        } else {
            String shareEventName = getShareEventName();
            String strKey = interfaceC1094210eTI.key();
            if (TextUtils.equals("save_local", strKey)) {
                strKey = LiveAudienceAvatarConfig.DEFAULT;
            }
            if (!TextUtils.isEmpty(shareEventName)) {
                if (ProfileManager.VERSION.equals(this.mInfo.LJFF.get("is_vs"))) {
                    EventMapBuilder eventMapBuilder = new EventMapBuilder();
                    eventMapBuilder.appendParam((HashMap<? extends String, ? extends String>) getVsCommonEventParams(this.mInfo.LJFF.get("vs_room_log_params")));
                    eventMapBuilder.appendParam("enter_from", this.mInfo.LJ);
                    eventMapBuilder.appendParam("enter_method", this.mEnterMethod);
                    eventMapBuilder.appendParam("platform", strKey);
                    eventMapBuilder.appendParam("share_mode", "shaped_qr_code");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3(shareEventName, eventMapBuilder.builder(), "com.ss.android.ugc.aweme.share.dialog.CommonQrShareDialog", "com.ss.android.ugc.aweme.share.dialog.CommonQrShareDialog", "clickShare", "(Landroid/view/View;Lcom/ss/android/ugc/aweme/sharer/Channel;)V", "0");
                } else if ("share_emoji_resource".equals(shareEventName) && (sharePackage = this.mSharePackage) != null) {
                    Bundle extras = sharePackage.getExtras();
                    EventMapBuilder eventMapBuilder2 = new EventMapBuilder();
                    eventMapBuilder2.appendParam("enter_from", extras.getString("enter_from"));
                    eventMapBuilder2.appendParam("emoji_set_id", extras.getLong("emoji_resource_id", 0L));
                    eventMapBuilder2.appendParam("emoji_author_id", extras.getString("author_id"));
                    eventMapBuilder2.appendParam("platform", "qrcode");
                    eventMapBuilder2.appendParam("chat_type", extras.getString("chat_type"));
                    eventMapBuilder2.appendParam("enter_method", extras.getString("enter_method"));
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("share_emoji_success", eventMapBuilder2.builder(), "com.ss.android.ugc.aweme.share.dialog.CommonQrShareDialog", "com.ss.android.ugc.aweme.share.dialog.CommonQrShareDialog", "clickShare", "(Landroid/view/View;Lcom/ss/android/ugc/aweme/sharer/Channel;)V", "0");
                } else {
                    EventMapBuilder eventMapBuilder3 = new EventMapBuilder();
                    eventMapBuilder3.appendParam((HashMap<? extends String, ? extends String>) this.mInfo.LJFF);
                    eventMapBuilder3.appendParam("enter_from", this.mInfo.LJ);
                    eventMapBuilder3.appendParam("enter_method", this.mEnterMethod);
                    eventMapBuilder3.appendParam("platform", strKey);
                    eventMapBuilder3.appendParam("share_mode", "shaped_qr_code");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3(shareEventName, eventMapBuilder3.builder(), "com.ss.android.ugc.aweme.share.dialog.CommonQrShareDialog", "com.ss.android.ugc.aweme.share.dialog.CommonQrShareDialog", "clickShare", "(Landroid/view/View;Lcom/ss/android/ugc/aweme/sharer/Channel;)V", "0");
                }
            }
            if (interfaceC1094210eTI.isInstalled(getContext())) {
                InterfaceC1093660eSP interfaceC1093660eSP = this.channelShareListener;
                if (interfaceC1093660eSP != null) {
                    interfaceC1093660eSP.LIZJ(interfaceC1094210eTI, true, null, getContext());
                }
                Activity activity = this.mContext;
                UGPermissionsCert uGPermissionsCert = UGPermissionsCert.LIZ;
                UGFileUtilsKt.doWithStoragePermission(activity, UGPermissionsCert.LJIIJ, new OnPermissionResult() { // from class: X.15rt
                    @Override // com.bytedance.android.ug.OnPermissionResult
                    public final void onSuccess() {
                        this.LIZIZ.saveShareImg2Gallery(interfaceC1094210eTI);
                    }
                });
            } else {
                DmtToast.makeNeutralToast(getContext(), interfaceC1094210eTI.LJIIIZ(getContext()), 0).show();
            }
        }
        InterfaceC20695315ro interfaceC20695315ro = this.mOnShareCallback;
        if (interfaceC20695315ro != null) {
            interfaceC20695315ro.onSuccess(interfaceC1094210eTI.key());
        }
        CrashlyticsWrapper.log(4, "BaseQRCodeShareDialog", O.C("CommonQrShareDialog click share, channel: ", interfaceC1094210eTI.key()));
    }

    public C20695515rq initQrShareHolder(Activity activity, ViewGroup viewGroup, C20695015rl c20695015rl) {
        return new C20695515rq(activity, c20695015rl);
    }

    public CommonQrShareDialog(Activity activity, C20695015rl c20695015rl, SharePackage sharePackage) {
        this(activity, c20695015rl, 0, "click_qr_code", "h,1:1", sharePackage);
    }

    public CommonQrShareDialog(Activity activity, C20695015rl c20695015rl, String str) {
        this(activity, c20695015rl, 0, "click_qr_code", str, null);
    }

    public CommonQrShareDialog(Activity activity, C20695015rl c20695015rl, String str, SharePackage sharePackage) {
        this(activity, c20695015rl, 0, "click_qr_code", str, sharePackage);
    }

    public CommonQrShareDialog(Activity activity, C20695015rl c20695015rl, int i, String str, SharePackage sharePackage) {
        super(activity);
        this.mContext = activity;
        this.mInfo = c20695015rl;
        this.mShareType = i;
        this.mShareChannel = str;
        this.mEnterMethod = "normal_share";
        this.mSharePackage = sharePackage;
    }

    public CommonQrShareDialog(Activity activity, C20695015rl c20695015rl, String str, int i, SharePackage sharePackage) {
        this(activity, c20695015rl, 0, "click_qr_code", str, i, sharePackage);
    }

    public CommonQrShareDialog(Activity activity, C20695015rl c20695015rl, int i, String str, String str2, SharePackage sharePackage) {
        super(activity);
        this.mShareType = -1;
        this.mInfo = c20695015rl;
        this.mContext = activity;
        this.mBgDrawable = i;
        this.mEnterMethod = str;
        this.mCoverRatioString = str2;
        this.mSharePackage = sharePackage;
    }

    public CommonQrShareDialog(Activity activity, C20695015rl c20695015rl, int i, String str, String str2, int i2, SharePackage sharePackage) {
        super(activity, i2);
        this.mShareType = -1;
        this.mInfo = c20695015rl;
        this.mContext = activity;
        this.mBgDrawable = i;
        this.mEnterMethod = str;
        this.mCoverRatioString = str2;
        this.mSharePackage = sharePackage;
    }
}
