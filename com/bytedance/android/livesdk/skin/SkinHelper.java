package com.bytedance.android.livesdk.skin;

import Y.AConsumerS117S0100000_30;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdkapi.depend.model.live.ActivityRoomSkinInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS363S0000000_10;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class SkinHelper {
    public static final SkinHelper INSTANCE = new SkinHelper();
    public static final Map<Integer, String> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(1, "背景皮肤"), TuplesKt.to(2, "快捷礼物icon"), TuplesKt.to(3, "礼物icon"), TuplesKt.to(4, "连线icon"), TuplesKt.to(5, "购物车icon"), TuplesKt.to(6, "小程序icon"), TuplesKt.to(7, "商业化组件icon"), TuplesKt.to(8, "更多icon"), TuplesKt.to(9, "关闭按钮"), TuplesKt.to(10, "评论框边框"), TuplesKt.to(11, "主播头像边框"), TuplesKt.to(12, "兜底边框"), TuplesKt.to(13, "分享icon"), TuplesKt.to(14, "直播间竖屏素材层背景"), TuplesKt.to(15, "聊天框-表情icon"), TuplesKt.to(16, "邀请私聊频道icon"), TuplesKt.to(17, "边看边聊-麦克风icon"), TuplesKt.to(18, "边看边聊-聊天框icon"), TuplesKt.to(19, "暂停icon(Android不用)"), TuplesKt.to(20, "播放icon"), TuplesKt.to(21, "边看边聊-麦克风闭麦icon"));

    @JvmStatic
    public static final boolean isNinePatch(int i) {
        return i == 10 || i == 18;
    }

    public final Map<Integer, String> getMap() {
        return LIZ;
    }

    @JvmStatic
    public static final boolean shouldChangeSkin(IRoom iRoom, int i) {
        return shouldChangeSkinNew(iRoom, i, true);
    }

    @JvmStatic
    public static final boolean shouldChangeLandscapeSkin(IRoom iRoom, int i) {
        ActivityRoomSkinInfo activityRoomSkinInfo;
        Map<Integer, IImageModel> map;
        ActivityRoomSkinInfo activityRoomSkinInfo2 = null;
        if (iRoom != null) {
            activityRoomSkinInfo2 = iRoom.getActivityRoomSkinInfo();
        }
        if (activityRoomSkinInfo2 == null || (activityRoomSkinInfo = iRoom.getActivityRoomSkinInfo()) == null || (map = activityRoomSkinInfo.horizontalImages) == null || map.get(Integer.valueOf(i)) == null) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final IImageModel getChangeSkinImageModel(IRoom iRoom, int i, boolean z) {
        ActivityRoomSkinInfo activityRoomSkinInfo;
        Map<Integer, IImageModel> map;
        ActivityRoomSkinInfo activityRoomSkinInfo2;
        if (z) {
            if (iRoom == null || (activityRoomSkinInfo2 = iRoom.getActivityRoomSkinInfo()) == null) {
                return null;
            }
            map = activityRoomSkinInfo2.verticalImages;
        } else {
            if (iRoom == null || (activityRoomSkinInfo = iRoom.getActivityRoomSkinInfo()) == null) {
                return null;
            }
            map = activityRoomSkinInfo.horizontalImages;
        }
        if (map == null) {
            return null;
        }
        return map.get(Integer.valueOf(i));
    }

    @JvmStatic
    public static final boolean shouldChangeSkinNew(IRoom iRoom, int i, boolean z) {
        Map<Integer, IImageModel> map;
        Map<Integer, IImageModel> map2;
        ActivityRoomSkinInfo activityRoomSkinInfo = null;
        if (iRoom != null) {
            activityRoomSkinInfo = iRoom.getActivityRoomSkinInfo();
        }
        if (activityRoomSkinInfo == null) {
            return false;
        }
        if (z) {
            ActivityRoomSkinInfo activityRoomSkinInfo2 = iRoom.getActivityRoomSkinInfo();
            if (activityRoomSkinInfo2 == null || (map2 = activityRoomSkinInfo2.verticalImages) == null || map2.get(Integer.valueOf(i)) == null) {
                return false;
            }
        } else {
            ActivityRoomSkinInfo activityRoomSkinInfo3 = iRoom.getActivityRoomSkinInfo();
            if (activityRoomSkinInfo3 == null || (map = activityRoomSkinInfo3.horizontalImages) == null || map.get(Integer.valueOf(i)) == null) {
                return false;
            }
        }
        return true;
    }

    @JvmStatic
    public static final void renderLandscapeSkin(IRoom iRoom, int i, View view) {
        Map<Integer, IImageModel> map;
        Map<Integer, IImageModel> map2;
        if (iRoom == null || view == null || iRoom.getActivityRoomSkinInfo() == null) {
            return;
        }
        ActivityRoomSkinInfo activityRoomSkinInfo = iRoom.getActivityRoomSkinInfo();
        IImageModel iImageModel = null;
        if (activityRoomSkinInfo != null && (map = activityRoomSkinInfo.horizontalImages) != null && map.get(Integer.valueOf(i)) != null) {
            ActivityRoomSkinInfo activityRoomSkinInfo2 = iRoom.getActivityRoomSkinInfo();
            if (activityRoomSkinInfo2 != null && (map2 = activityRoomSkinInfo2.horizontalImages) != null) {
                iImageModel = map2.get(Integer.valueOf(i));
            }
            Observable<Bitmap> observableDoOnError = LiveImageUtils.LJIIJ(iImageModel).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnNext(new AConsumerS117S0100000_30((Function1) new ALambdaS888S0100000_4(view, 63), 554)).doOnError(new AConsumerS117S0100000_30((Function1) AFLambdaS363S0000000_10.get$arr$(9), 554));
            if (observableDoOnError != null) {
                observableDoOnError.subscribe();
            }
        }
    }

    @JvmStatic
    public static final boolean renderView(int i, IRoom iRoom, View view) {
        Map<Integer, IImageModel> map;
        if (iRoom == null || view == null || iRoom.getActivityRoomSkinInfo() == null) {
            return false;
        }
        ActivityRoomSkinInfo activityRoomSkinInfo = iRoom.getActivityRoomSkinInfo();
        IImageModel iImageModel = null;
        if (activityRoomSkinInfo != null && (map = activityRoomSkinInfo.verticalImages) != null && map.get(Integer.valueOf(i)) != null) {
            Map<Integer, IImageModel> map2 = activityRoomSkinInfo.verticalImages;
            if (map2 != null) {
                iImageModel = map2.get(Integer.valueOf(i));
            }
            Observable<Bitmap> observableDoOnError = LiveImageUtils.LJIIJ(iImageModel).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnNext(new AConsumerS117S0100000_30((Function1) new ALambdaS888S0100000_4(view, 62), 554)).doOnError(new AConsumerS117S0100000_30((Function1) AFLambdaS363S0000000_10.get$arr$(8), 554));
            if (observableDoOnError != null) {
                observableDoOnError.subscribe();
                return true;
            }
            return true;
        }
        return true;
    }

    @JvmStatic
    public static final DraweeController setIcon(int i, IRoom iRoom, HSImageView hSImageView, Function0<Unit> onStart) {
        Intrinsics.checkNotNullParameter(onStart, "onStart");
        return setIconNew(i, iRoom, hSImageView, true, null, onStart);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001d  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean renderNinePatch2View(int r4, com.bytedance.android.livesdkapi.depend.model.live.IRoom r5, final android.view.View r6, boolean r7) {
        /*
            r3 = 0
            if (r5 == 0) goto L45
            if (r6 == 0) goto L45
            if (r7 == 0) goto L2f
            com.bytedance.android.livesdkapi.depend.model.live.ActivityRoomSkinInfo r0 = r5.getActivityRoomSkinInfo()
            if (r0 == 0) goto L44
            java.util.Map<java.lang.Integer, com.bytedance.android.live.api.IImageModel> r1 = r0.verticalImages
            if (r1 == 0) goto L44
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            java.lang.Object r2 = r1.get(r0)
            com.bytedance.android.live.api.IImageModel r2 = (com.bytedance.android.live.api.IImageModel) r2
        L1b:
            if (r2 == 0) goto L44
            android.content.Context r0 = X.C1621630sBy.LJI()
            boolean r1 = X.C1639130seC.LIZ(r0)
            X.0rgw r0 = new X.0rgw
            r0.<init>()
            com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils.LJIJI(r6, r2, r1, r0)
            r0 = 1
            return r0
        L2f:
            com.bytedance.android.livesdkapi.depend.model.live.ActivityRoomSkinInfo r0 = r5.getActivityRoomSkinInfo()
            if (r0 == 0) goto L44
            java.util.Map<java.lang.Integer, com.bytedance.android.live.api.IImageModel> r1 = r0.horizontalImages
            if (r1 == 0) goto L44
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            java.lang.Object r2 = r1.get(r0)
            com.bytedance.android.live.api.IImageModel r2 = (com.bytedance.android.live.api.IImageModel) r2
            goto L1b
        L44:
            return r3
        L45:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.skin.SkinHelper.renderNinePatch2View(int, com.bytedance.android.livesdkapi.depend.model.live.IRoom, android.view.View, boolean):boolean");
    }

    @JvmStatic
    public static final DraweeController setIconNew(int i, IRoom iRoom, HSImageView hSImageView, boolean z, String str, final Function0<Unit> onStart) {
        List<String> urls;
        Intrinsics.checkNotNullParameter(onStart, "onStart");
        if (iRoom == null || hSImageView == null || iRoom.getActivityRoomSkinInfo() == null) {
            return null;
        }
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        INSTANCE.getClass();
        if (TextUtils.isEmpty(str)) {
            IImageModel changeSkinImageModel = getChangeSkinImageModel(iRoom, i, z);
            if (changeSkinImageModel != null && (urls = changeSkinImageModel.getUrls()) != null && (!urls.isEmpty())) {
                str = urls.get(0);
            } else {
                str = null;
            }
        }
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(str);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<Object>() { // from class: X.0oi5
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str2, Object obj, final Animatable animatable) {
                if (animatable != null) {
                    animatable.start();
                }
                onStart.invoke();
                if (animatable instanceof AnimatedDrawable2) {
                    ((AnimatedDrawable2) animatable).setAnimationListener(new BaseAnimationListener() { // from class: X.0s3q
                        public int a = -1;

                        @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationStart(AnimatedDrawable2 animatedDrawable2) {
                        }

                        @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationStop(AnimatedDrawable2 animatedDrawable2) {
                        }

                        @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationFrame(AnimatedDrawable2 animatedDrawable2, int i2) {
                            AnimatedDrawable2 animatedDrawable22;
                            if (i2 < this.a && (animatedDrawable22 = (AnimatedDrawable2) animatable) != null) {
                                animatedDrawable22.stop();
                            }
                            this.a = i2;
                        }
                    });
                }
            }
        });
        AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
        hSImageView.setController(abstractDraweeControllerBuild);
        return abstractDraweeControllerBuild;
    }
}
