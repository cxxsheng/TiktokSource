package com.bytedance.minigame.merge.appbase.media.chooser.adapter;

import X.C0XNL;
import android.app.Activity;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.ui.toast.ToastManager;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.media.BdpMediaEntity;
import com.bytedance.minigame.merge.appbase.media.chooser.BdpMediaCaptureUtils;
import com.bytedance.minigame.merge.appbase.media.chooser.BdpMediaPickConfig;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.io.File;
import java.util.ArrayList;

/* loaded from: classes30.dex */
public class BdpMediaGridAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public Activity activity;
    public ArrayList<BdpMediaEntity> allMedias;
    public int cameraType;
    public long maxSelect;
    public long maxSize;
    public BdpActivityResultRequest.Callback onCaptureActivityResultCallback;
    public OnRecyclerViewItemClickListener onItemClickListener = null;
    public ArrayList<BdpMediaEntity> selectMedias;
    public VideoThumbLoader thumbLoader;

    /* loaded from: classes52.dex */
    public interface OnRecyclerViewItemClickListener {
        void onItemClick(View view, BdpMediaEntity bdpMediaEntity, ArrayList<BdpMediaEntity> arrayList);
    }

    public ArrayList<BdpMediaEntity> getSelectMedias() {
        return this.selectMedias;
    }

    public int getItemWidth() {
        int screenWidth = UIUtils.getScreenWidth(this.activity);
        int i = BdpMediaPickConfig.GridSpanCount;
        return (screenWidth / i) - i;
    }

    public void openImageCapture() {
        BdpMediaCaptureUtils.openImageCapture(this.activity, new BdpActivityResultRequest.Callback() { // from class: com.bytedance.minigame.merge.appbase.media.chooser.adapter.BdpMediaGridAdapter.1
            @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
            public void onActivityResult(int i, int i2, Intent intent) {
                BdpActivityResultRequest.Callback callback = BdpMediaGridAdapter.this.onCaptureActivityResultCallback;
                if (callback != null) {
                    callback.onActivityResult(i, i2, intent);
                }
            }
        });
    }

    public void openVideoCapture() {
        BdpMediaCaptureUtils.openVideoCapture(this.activity, 60, new BdpActivityResultRequest.Callback() { // from class: com.bytedance.minigame.merge.appbase.media.chooser.adapter.BdpMediaGridAdapter.2
            @Override // com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest.Callback
            public void onActivityResult(int i, int i2, Intent intent) {
                BdpActivityResultRequest.Callback callback = BdpMediaGridAdapter.this.onCaptureActivityResultCallback;
                if (callback != null) {
                    callback.onActivityResult(i, i2, intent);
                }
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        int i = this.cameraType;
        if (i != 1 && i != 2) {
            return this.allMedias.size();
        }
        return this.allMedias.size() + 1;
    }

    public void setOnItemClickListener(OnRecyclerViewItemClickListener onRecyclerViewItemClickListener) {
        this.onItemClickListener = onRecyclerViewItemClickListener;
    }

    public void updateAdapter(ArrayList<BdpMediaEntity> arrayList) {
        this.allMedias = arrayList;
        notifyDataSetChanged();
    }

    public void updateSelectAdapter(ArrayList<BdpMediaEntity> arrayList) {
        if (arrayList != null) {
            this.selectMedias = arrayList;
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (i == 0) {
            int i2 = this.cameraType;
            if (i2 == 2 || i2 == 1) {
                return i2;
            }
            return 0;
        }
        return 0;
    }

    /* loaded from: classes45.dex */
    public class CameraHolder extends RecyclerView.ViewHolder {
        public TextView cameraText;

        public CameraHolder(View view) {
            super(view);
            this.cameraText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.axr);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.itemView, new AbsListView.LayoutParams(-1, BdpMediaGridAdapter.this.getItemWidth()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener() { // from class: com.bytedance.minigame.merge.appbase.media.chooser.adapter.BdpMediaGridAdapter.CameraHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    com_bytedance_minigame_merge_appbase_media_chooser_adapter_BdpMediaGridAdapter$CameraHolder$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view2);
                }

                public void com_bytedance_minigame_merge_appbase_media_chooser_adapter_BdpMediaGridAdapter$CameraHolder$1__onClick$___twin___(View view2) {
                    BdpMediaGridAdapter bdpMediaGridAdapter = BdpMediaGridAdapter.this;
                    int i = bdpMediaGridAdapter.cameraType;
                    if (i == 1) {
                        bdpMediaGridAdapter.openImageCapture();
                    } else {
                        if (i != 2) {
                            return;
                        }
                        bdpMediaGridAdapter.openVideoCapture();
                    }
                }

                public static void com_bytedance_minigame_merge_appbase_media_chooser_adapter_BdpMediaGridAdapter$CameraHolder$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass1 anonymousClass1, View view2) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_bytedance_minigame_merge_appbase_media_chooser_adapter_BdpMediaGridAdapter$CameraHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view2);
                    } else {
                        OperateMonitor.onClick(view2, anonymousClass1.getClass().getName());
                        com_bytedance_minigame_merge_appbase_media_chooser_adapter_BdpMediaGridAdapter$CameraHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view2);
                    }
                }

                public static void com_bytedance_minigame_merge_appbase_media_chooser_adapter_BdpMediaGridAdapter$CameraHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass1 anonymousClass1, View view2) {
                    String simpleName;
                    anonymousClass1.com_bytedance_minigame_merge_appbase_media_chooser_adapter_BdpMediaGridAdapter$CameraHolder$1__onClick$___twin___(view2);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass1.toString());
                            sb.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.app.med.cho3.ada.BdpMediaGridAdapter$CameraHolder$1", "com_bytedance_minigame_merge_appbase_media_chooser_adapter_BdpMediaGridAdapter$CameraHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i != 1 && i != 2) {
            return new MyViewHolder(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d255f, viewGroup, false));
        }
        return new CameraHolder(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d0588, viewGroup, false));
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        public ImageView check_image;
        public View mask_view;
        public ImageView media_image;
        public TextView textView_size;
        public RelativeLayout video_info;

        public MyViewHolder(View view) {
            super(view);
            this.media_image = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.axs);
            this.check_image = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.aw7);
            this.mask_view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.axq);
            this.video_info = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ax__res_0x7f0a0a5f);
            this.textView_size = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ax3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.itemView, new AbsListView.LayoutParams(-1, BdpMediaGridAdapter.this.getItemWidth()));
            this.check_image.setSelected(false);
        }
    }

    public boolean checkIsOverLimit(BdpMediaEntity bdpMediaEntity, boolean z) {
        if (this.selectMedias.size() >= this.maxSelect && !z) {
            ToastManager.getGlobalInstance().showToast(this.activity, ResUtils.getString(R.string.__res_0x7f115cb1), 1500L);
            return true;
        }
        if (bdpMediaEntity.size > this.maxSize) {
            ToastManager globalInstance = ToastManager.getGlobalInstance();
            Activity activity = this.activity;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(ResUtils.getString(R.string.__res_0x7f115cb2));
            sb.append(IOUtils.fileSize(this.maxSize));
            globalInstance.showToast(activity, StringBuilderCache.release(sb), 1500L);
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) throws Throwable {
        String strRelease;
        String str;
        if (viewHolder instanceof CameraHolder) {
            CameraHolder cameraHolder = (CameraHolder) viewHolder;
            int i2 = this.cameraType;
            if (i2 == 1) {
                cameraHolder.cameraText.setText(ResUtils.getString(R.string.__res_0x7f115cdb));
                return;
            } else {
                if (i2 != 2) {
                    return;
                }
                cameraHolder.cameraText.setText(ResUtils.getString(R.string.__res_0x7f115cdc));
                return;
            }
        }
        int i3 = this.cameraType;
        if (i3 == 1 || i3 == 2) {
            i--;
        }
        if (viewHolder instanceof MyViewHolder) {
            final MyViewHolder myViewHolder = (MyViewHolder) viewHolder;
            final BdpMediaEntity bdpMediaEntity = this.allMedias.get(i);
            int i4 = 0;
            if (bdpMediaEntity.mediaType == 3) {
                String videoThumbPath = BdpMediaCaptureUtils.getVideoThumbPath(this.activity, bdpMediaEntity.id);
                if (videoThumbPath != null && new File(videoThumbPath).exists()) {
                    BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(new File(videoThumbPath));
                    bdpLoadImageOptions.centerCrop();
                    bdpLoadImageOptions.resize(getItemWidth(), getItemWidth());
                    bdpLoadImageOptions.into(myViewHolder.media_image);
                    ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(this.activity, bdpLoadImageOptions);
                } else {
                    this.thumbLoader.showThumb(bdpMediaEntity.path, myViewHolder.media_image);
                }
                myViewHolder.video_info.setVisibility(0);
                long j = bdpMediaEntity.duration;
                int i5 = (int) (j / 3600000);
                int i6 = (int) ((j % 3600000) / 60000);
                int i7 = (int) ((j % 60000) / 1000);
                StringBuilder sb = StringBuilderCache.get();
                String str2 = "";
                if (i5 <= 0) {
                    strRelease = "";
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(i5);
                    sb2.append(Constants.COLON_SEPARATOR);
                    strRelease = StringBuilderCache.release(sb2);
                }
                sb.append(strRelease);
                if (i6 >= 10) {
                    str = "";
                } else {
                    str = "0";
                }
                sb.append(str);
                sb.append(i6);
                sb.append(Constants.COLON_SEPARATOR);
                if (i7 < 10) {
                    str2 = "0";
                }
                sb.append(str2);
                sb.append(i7);
                myViewHolder.textView_size.setText(StringBuilderCache.release(sb));
            } else {
                BdpLoadImageOptions bdpLoadImageOptions2 = new BdpLoadImageOptions(new File(bdpMediaEntity.path));
                bdpLoadImageOptions2.centerCrop();
                bdpLoadImageOptions2.resize(getItemWidth(), getItemWidth());
                bdpLoadImageOptions2.into(myViewHolder.media_image);
                ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(this.activity, bdpLoadImageOptions2);
                myViewHolder.video_info.setVisibility(4);
            }
            boolean zContains = this.selectMedias.contains(bdpMediaEntity);
            View view = myViewHolder.mask_view;
            if (!zContains) {
                i4 = 4;
            }
            view.setVisibility(i4);
            myViewHolder.check_image.setSelected(zContains);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(myViewHolder.media_image, new View.OnClickListener() { // from class: com.bytedance.minigame.merge.appbase.media.chooser.adapter.BdpMediaGridAdapter.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    com_bytedance_minigame_merge_appbase_media_chooser_adapter_BdpMediaGridAdapter$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view2);
                }

                public void com_bytedance_minigame_merge_appbase_media_chooser_adapter_BdpMediaGridAdapter$3__onClick$___twin___(View view2) {
                    int i8;
                    boolean zContains2 = BdpMediaGridAdapter.this.selectMedias.contains(bdpMediaEntity);
                    if (BdpMediaGridAdapter.this.checkIsOverLimit(bdpMediaEntity, zContains2)) {
                        return;
                    }
                    View view3 = myViewHolder.mask_view;
                    if (zContains2) {
                        i8 = 4;
                    } else {
                        i8 = 0;
                    }
                    view3.setVisibility(i8);
                    myViewHolder.check_image.setSelected(!zContains2);
                    if (zContains2) {
                        BdpMediaGridAdapter.this.selectMedias.remove(bdpMediaEntity);
                    } else {
                        BdpMediaGridAdapter.this.selectMedias.add(bdpMediaEntity);
                    }
                    BdpMediaGridAdapter bdpMediaGridAdapter = BdpMediaGridAdapter.this;
                    bdpMediaGridAdapter.onItemClickListener.onItemClick(view2, bdpMediaEntity, bdpMediaGridAdapter.selectMedias);
                }

                public static void com_bytedance_minigame_merge_appbase_media_chooser_adapter_BdpMediaGridAdapter$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass3 anonymousClass3, View view2) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_bytedance_minigame_merge_appbase_media_chooser_adapter_BdpMediaGridAdapter$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass3, view2);
                    } else {
                        OperateMonitor.onClick(view2, anonymousClass3.getClass().getName());
                        com_bytedance_minigame_merge_appbase_media_chooser_adapter_BdpMediaGridAdapter$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass3, view2);
                    }
                }

                public static void com_bytedance_minigame_merge_appbase_media_chooser_adapter_BdpMediaGridAdapter$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass3 anonymousClass3, View view2) {
                    String simpleName;
                    anonymousClass3.com_bytedance_minigame_merge_appbase_media_chooser_adapter_BdpMediaGridAdapter$3__onClick$___twin___(view2);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(System.currentTimeMillis());
                            sb3.append(",2,");
                            sb3.append(anonymousClass3.toString());
                            sb3.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb3.append(simpleName);
                            sb3.append(',');
                            sb3.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb3.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.app.med.cho3.ada.BdpMediaGridAdapter$3", "com_bytedance_minigame_merge_appbase_media_chooser_adapter_BdpMediaGridAdapter$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    public BdpMediaGridAdapter(Activity activity, int i, ArrayList<BdpMediaEntity> arrayList, ArrayList<BdpMediaEntity> arrayList2, int i2, long j, BdpActivityResultRequest.Callback callback) {
        this.selectMedias = new ArrayList<>();
        this.cameraType = 0;
        this.activity = activity;
        if (arrayList2 != null) {
            this.selectMedias = arrayList2;
        }
        this.allMedias = arrayList;
        this.maxSelect = i2;
        this.maxSize = j;
        this.cameraType = i;
        this.onCaptureActivityResultCallback = callback;
        this.thumbLoader = new VideoThumbLoader();
    }
}
