package com.ss.android.ugc.aweme.teen.commonfeed.flashmob;

import X.AbstractC1311350k7W;
import X.C0XUE;
import X.C1295300jhd;
import X.C1298460jmj;
import X.C1305550jyA;
import X.C1305840jyd;
import X.C1308580k33;
import X.C1315804yf;
import X.C874400YBv;
import X.ViewTreeObserverOnGlobalLayoutListenerC1318600kJD;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS65S0100000_28;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.references.CloseableReference;
import com.facebook.drawee.drawable.ArrayDrawable;
import com.facebook.drawee.drawable.ForwardingDrawable;
import com.facebook.drawee.generic.RootDrawable;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import com.facebook.imagepipeline.request.BasePostprocessor;
import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.TeenCreationSticker;
import com.ss.android.ugc.aweme.teen.TeenInteractSticker;
import com.ss.android.ugc.aweme.teen.base.constants.TeenPanelType;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.ScrollSwitchViewModel;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class FlashMobStickerPresenter extends AbstractC1311350k7W {
    public final int g;
    public ViewGroup h;
    public ViewGroup i;
    public TextView j;
    public SmartImageView k;
    public SmartImageView l;

    /* renamed from: m, reason: collision with root package name */
    public SmartImageView f12925m;
    public SmartImageView n;
    public TextView o;
    public TextView p;
    public View q;
    public TeenInteractSticker r;
    public final List<SmartImageView> s = new ArrayList();

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f12926t = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(558));
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 730));
    public final Lazy v = C0XUE.LIZJ(C1305840jyd.class, new ALambdaS859S0100000_28(this, 732));
    public final Lazy w = C0XUE.LIZJ(FlashMobDetailViewModel.class, new ALambdaS859S0100000_28(this, 731));
    public CompositeDisposable x;

    public final int U() {
        return ((Number) this.f12926t.getValue()).intValue();
    }

    public final FlashMobDetailViewModel V() {
        return (FlashMobDetailViewModel) this.w.getValue();
    }

    @Override // X.AbstractC1311350k7W
    public final void T() {
        String title;
        long jLongValue;
        String btnDesc;
        Long count;
        List<User> authors;
        int size;
        UrlModel avatarMedium;
        final boolean z;
        Drawable drawable;
        List<User> authors2;
        User user;
        TextView textView = this.j;
        String btnDesc2 = null;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvStickerTitle");
            textView = null;
        }
        TeenInteractSticker teenInteractSticker = this.r;
        if (teenInteractSticker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flashMobSticker");
            teenInteractSticker = null;
        }
        TeenCreationSticker teenCreationSticker = teenInteractSticker.getTeenCreationSticker();
        if (teenCreationSticker != null) {
            title = teenCreationSticker.getTitle();
        } else {
            title = null;
        }
        textView.setText(title);
        TeenInteractSticker teenInteractSticker2 = this.r;
        if (teenInteractSticker2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flashMobSticker");
            teenInteractSticker2 = null;
        }
        TeenCreationSticker teenCreationSticker2 = teenInteractSticker2.getTeenCreationSticker();
        boolean z2 = false;
        if (teenCreationSticker2 != null && (authors = teenCreationSticker2.getAuthors()) != null && (size = authors.size()) > 0) {
            Iterator it = ((ArrayList) this.s).iterator();
            int i = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                SimpleDraweeView simpleDraweeView = (SimpleDraweeView) next;
                if (i < size) {
                    TeenInteractSticker teenInteractSticker3 = this.r;
                    if (teenInteractSticker3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("flashMobSticker");
                        teenInteractSticker3 = null;
                    }
                    TeenCreationSticker teenCreationSticker3 = teenInteractSticker3.getTeenCreationSticker();
                    if (teenCreationSticker3 != null && (authors2 = teenCreationSticker3.getAuthors()) != null && (user = authors2.get(i)) != null) {
                        avatarMedium = user.getAvatarMedium();
                    } else {
                        avatarMedium = null;
                    }
                    if (i != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    BasePostprocessor basePostprocessor = new BasePostprocessor() { // from class: X.0wDr
                        @Override // com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
                        public final CloseableReference<Bitmap> process(Bitmap sourceBitmap, PlatformBitmapFactory bitmapFactory) {
                            Intrinsics.checkNotNullParameter(sourceBitmap, "sourceBitmap");
                            Intrinsics.checkNotNullParameter(bitmapFactory, "bitmapFactory");
                            CloseableReference<Bitmap> closeableReferenceCreateBitmap = bitmapFactory.createBitmap(this.LIZ.U(), this.LIZ.U());
                            try {
                                Canvas canvas = new Canvas(closeableReferenceCreateBitmap.get());
                                Paint paint = new Paint();
                                paint.setAntiAlias(true);
                                RectF rectF = new RectF(new Rect(0, 0, this.LIZ.U(), this.LIZ.U()));
                                Path path = new Path();
                                path.addArc(rectF, 0.0f, 360.0f);
                                canvas.drawARGB(0, 0, 0, 0);
                                canvas.drawPath(path, paint);
                                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                                float fMax = Math.max(this.LIZ.U() / sourceBitmap.getWidth(), this.LIZ.U() / sourceBitmap.getHeight());
                                Matrix matrix = new Matrix();
                                matrix.postScale(fMax, fMax);
                                canvas.drawBitmap(sourceBitmap, matrix, paint);
                                if (z) {
                                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                                    float fWidth = r4.width() / 2.0f;
                                    canvas.drawCircle(-((Number) this.LIZ.u.getValue()).intValue(), fWidth, fWidth, paint);
                                }
                                CloseableReference<Bitmap> closeableReferenceCloneOrNull = CloseableReference.cloneOrNull(closeableReferenceCreateBitmap);
                                Intrinsics.checkNotNull(closeableReferenceCloneOrNull);
                                return closeableReferenceCloneOrNull;
                            } finally {
                                CloseableReference.closeSafely(closeableReferenceCreateBitmap);
                            }
                        }
                    };
                    Intrinsics.checkNotNullParameter(simpleDraweeView, "<this>");
                    Drawable topLevelDrawable = simpleDraweeView.getHierarchy().getTopLevelDrawable();
                    if (topLevelDrawable instanceof RootDrawable) {
                        Drawable current = ((ForwardingDrawable) topLevelDrawable).getCurrent();
                        if ((current instanceof ArrayDrawable) && (drawable = ((ArrayDrawable) current).getDrawable(2)) != null && drawable.isVisible() && simpleDraweeView.getWidth() != 0 && simpleDraweeView.getHeight() != 0) {
                            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(simpleDraweeView.getWidth(), simpleDraweeView.getHeight(), Bitmap.Config.ARGB_8888);
                            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                            drawable.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
                            simpleDraweeView.getHierarchy().setFadeDuration(0);
                            simpleDraweeView.getHierarchy().setPlaceholderImage(new BitmapDrawable(simpleDraweeView.getResources(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
                        }
                    }
                    FrescoHelper.LJ(simpleDraweeView, avatarMedium, U(), U(), basePostprocessor, null);
                } else {
                    UiExtKt.LJIILL(simpleDraweeView);
                }
                i = i2;
            }
        }
        TeenInteractSticker teenInteractSticker4 = this.r;
        if (teenInteractSticker4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flashMobSticker");
            teenInteractSticker4 = null;
        }
        TeenCreationSticker teenCreationSticker4 = teenInteractSticker4.getTeenCreationSticker();
        if (teenCreationSticker4 != null && (count = teenCreationSticker4.getCount()) != null) {
            jLongValue = count.longValue();
        } else {
            jLongValue = 0;
        }
        if (jLongValue > 0) {
            TextView textView3 = this.o;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvOtherCount");
                textView3 = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append('+');
            sb.append(C874400YBv.LIZ(jLongValue));
            textView3.setText(StringBuilderCache.release(sb));
        } else {
            TextView textView4 = this.o;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvOtherCount");
                textView4 = null;
            }
            UiExtKt.LJIILL(textView4);
        }
        TeenInteractSticker teenInteractSticker5 = this.r;
        if (teenInteractSticker5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flashMobSticker");
            teenInteractSticker5 = null;
        }
        TeenCreationSticker teenCreationSticker5 = teenInteractSticker5.getTeenCreationSticker();
        if (teenCreationSticker5 == null || (btnDesc = teenCreationSticker5.getBtnDesc()) == null || btnDesc.length() == 0) {
            z2 = true;
        }
        if (z2) {
            TextView textView5 = this.p;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvButtonText");
            } else {
                textView2 = textView5;
            }
            textView2.setText(R.string.__res_0x7f11888d);
            return;
        }
        TextView textView6 = this.p;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvButtonText");
            textView6 = null;
        }
        TeenInteractSticker teenInteractSticker6 = this.r;
        if (teenInteractSticker6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flashMobSticker");
            teenInteractSticker6 = null;
        }
        TeenCreationSticker teenCreationSticker6 = teenInteractSticker6.getTeenCreationSticker();
        if (teenCreationSticker6 != null) {
            btnDesc2 = teenCreationSticker6.getBtnDesc();
        }
        textView6.setText(btnDesc2);
    }

    @Override // X.AbstractC1311350k7W
    public final void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (C1295300jhd.LIZ()) {
            ScrollSwitchViewModel.Companion.get(QPresenterKt.getActivity(this)).getScreenOrientation().observe(fragment, new C1315804yf(new ALambdaS912S0100000_28(this, 417)));
            return;
        }
        ViewGroup viewGroup = this.i;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerRoot");
            viewGroup = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewGroup.getViewTreeObserver(), new ViewTreeObserverOnGlobalLayoutListenerC1318600kJD(this));
    }

    public FlashMobStickerPresenter(@TeenPanelType int i) {
        this.g = i;
    }

    public final void W(String str) {
        String enterFrom;
        String aid;
        String authorUid;
        String str2;
        String effectId;
        String enterFrom2;
        String resourceId;
        String effectId2;
        String aid2;
        String authorUid2;
        MobParams mobParams;
        HashMap<String, String> extraMob;
        MobParams mobParams2;
        MobParams mobParams3;
        HashMap<String, String> extraMob2;
        MobParams mobParams4;
        C1305550jyA c1305550jyA = C1305550jyA.LIZIZ;
        Context context = getQContext().context();
        C1308580k33 c1308580k33 = this.c;
        String str3 = null;
        if (c1308580k33 != null && (mobParams4 = c1308580k33.c) != null) {
            enterFrom = mobParams4.getEnterFrom();
        } else {
            enterFrom = null;
        }
        Aweme aweme = this.d;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Aweme aweme2 = this.d;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        } else {
            authorUid = null;
        }
        C1308580k33 c1308580k332 = this.c;
        if (c1308580k332 != null && (mobParams3 = c1308580k332.c) != null && (extraMob2 = mobParams3.getExtraMob()) != null) {
            str2 = extraMob2.get("pedia_id");
        } else {
            str2 = null;
        }
        TeenInteractSticker teenInteractSticker = this.r;
        if (teenInteractSticker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flashMobSticker");
            teenInteractSticker = null;
        }
        TeenCreationSticker teenCreationSticker = teenInteractSticker.getTeenCreationSticker();
        if (teenCreationSticker != null) {
            effectId = teenCreationSticker.getEffectId();
        } else {
            effectId = null;
        }
        c1305550jyA.checkAndJumpToRecord(context, "RecordTab", "0", enterFrom, str, aid, authorUid, str2, effectId, null);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        C1308580k33 c1308580k333 = this.c;
        if (c1308580k333 != null && (mobParams2 = c1308580k333.c) != null) {
            enterFrom2 = mobParams2.getEnterFrom();
        } else {
            enterFrom2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom2);
        eventMapBuilderNewBuilder.appendParam("shoot_way", str);
        TeenInteractSticker teenInteractSticker2 = this.r;
        if (teenInteractSticker2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flashMobSticker");
            teenInteractSticker2 = null;
        }
        TeenCreationSticker teenCreationSticker2 = teenInteractSticker2.getTeenCreationSticker();
        if (teenCreationSticker2 != null) {
            resourceId = teenCreationSticker2.getResourceId();
        } else {
            resourceId = null;
        }
        eventMapBuilderNewBuilder.appendParam("activity_id", resourceId);
        TeenInteractSticker teenInteractSticker3 = this.r;
        if (teenInteractSticker3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flashMobSticker");
            teenInteractSticker3 = null;
        }
        TeenCreationSticker teenCreationSticker3 = teenInteractSticker3.getTeenCreationSticker();
        if (teenCreationSticker3 != null) {
            effectId2 = teenCreationSticker3.getEffectId();
        } else {
            effectId2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("effect_id", effectId2);
        Aweme aweme3 = this.d;
        if (aweme3 != null) {
            aid2 = aweme3.getAid();
        } else {
            aid2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("from_group_id", aid2);
        Aweme aweme4 = this.d;
        if (aweme4 != null) {
            authorUid2 = aweme4.getAuthorUid();
        } else {
            authorUid2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("from_author_id", authorUid2);
        C1308580k33 c1308580k334 = this.c;
        if (c1308580k334 != null && (mobParams = c1308580k334.c) != null && (extraMob = mobParams.getExtraMob()) != null) {
            str3 = extraMob.get("pedia_id");
        }
        eventMapBuilderNewBuilder.appendParam("from_pedia_id", str3);
        eventMapBuilderNewBuilder.appendParam("special_show_type", LiveAudienceAvatarConfig.DEFAULT);
        eventMapBuilderNewBuilder.appendParam("shoot_type", LiveAudienceAvatarConfig.DEFAULT);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        Intrinsics.checkNotNull(mapBuilder);
        c1298460jmj.onEvent("shoot", mapBuilder);
    }

    @Override // X.AbstractC1311350k7W
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.i = (ViewGroup) getQuery().find(R.id.y5g).view();
        this.j = (TextView) getQuery().find(R.id._3a6_res_0x7f0abe86).view();
        this.k = (SmartImageView) getQuery().find(R.id.y2x).view();
        this.l = (SmartImageView) getQuery().find(R.id.y2y).view();
        this.f12925m = (SmartImageView) getQuery().find(R.id.y2z).view();
        this.n = (SmartImageView) getQuery().find(R.id.y20).view();
        this.o = (TextView) getQuery().find(R.id._2uc_res_0x7f0abb41).view();
        this.p = (TextView) getQuery().find(R.id._1t2_res_0x7f0ab4e9).view();
        this.q = getQuery().find(R.id.n_j).view();
        ViewGroup viewGroup = this.i;
        View view = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerRoot");
            viewGroup = null;
        }
        ViewParent parent = viewGroup.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        this.h = (ViewGroup) parent;
        List<SmartImageView> list = this.s;
        SmartImageView smartImageView = this.k;
        if (smartImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerAvatar1");
            smartImageView = null;
        }
        ((ArrayList) list).add(smartImageView);
        List<SmartImageView> list2 = this.s;
        SmartImageView smartImageView2 = this.l;
        if (smartImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerAvatar2");
            smartImageView2 = null;
        }
        ((ArrayList) list2).add(smartImageView2);
        List<SmartImageView> list3 = this.s;
        SmartImageView smartImageView3 = this.f12925m;
        if (smartImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerAvatar3");
            smartImageView3 = null;
        }
        ((ArrayList) list3).add(smartImageView3);
        List<SmartImageView> list4 = this.s;
        SmartImageView smartImageView4 = this.n;
        if (smartImageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerAvatar4");
            smartImageView4 = null;
        }
        ((ArrayList) list4).add(smartImageView4);
        ViewGroup viewGroup2 = this.i;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerRoot");
            viewGroup2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup2, new ACListenerS65S0100000_28(this, 80));
        View view2 = this.q;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("layToShoot");
        } else {
            view = view2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, MessageConstant.MessageType.MESSAGE_REVOKE));
    }

    public final void X(Fragment fragment, Aweme aweme, TeenInteractSticker flashMobSticker, View view, MobParams mobParams) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(flashMobSticker, "flashMobSticker");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        this.r = flashMobSticker;
        C1308580k33 c1308580k33 = new C1308580k33();
        c1308580k33.a = aweme;
        c1308580k33.b = fragment;
        c1308580k33.c = mobParams;
        bind(c1308580k33, view, null);
    }
}
