package com.ss.android.ugc.aweme.im.sdk.detail;

import X.C06SA;
import X.C0G0D;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1833960xiR;
import X.C1835430xko;
import X.C1838770xqC;
import X.C1849320y7D;
import X.C1866710yZG;
import X.InterfaceC1833140xh7;
import X.InterfaceC1834850xjs;
import X.InterfaceC2201251Aym;
import Y.ACallableS414S0100000_27;
import Y.ACallableS423S0100000_36;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.net.Uri;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.im.core.client.callback.IRequestListener2;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.listener.BaseRequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.ChatProfileLogger;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.RefreshFrom;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.detail.ImAvatarPreviewFragment;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.exview.ImImageView;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ImAvatarPreviewFragment extends IMBaseFragment implements WeakHandler.IHandler, InterfaceC2201251Aym {
    public ImageRequest A;
    public ObjectAnimator B;
    public boolean C;
    public final C1833960xiR D;
    public Map<Integer, View> g;
    public final Lazy h;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10678m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public String q;
    public AvatarUri r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f10679t;
    public boolean u;
    public String v;
    public Conversation w;
    public String x;
    public InterfaceC1833140xh7 y;
    public int z;

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final String getFragmentTag() {
        return "ImAvatarPreviewFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d17f4;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/detail/ImAvatarPreviewFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ImAvatarPreviewFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final int uV(int i) {
        return 0;
    }

    public ImAvatarPreviewFragment() {
        this(null, null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        ObjectAnimator objectAnimator = this.B;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.g.clear();
    }

    @Override // X.InterfaceC2201251Aym
    public final void onUploadAvatar() {
        C06SA c06sa;
        IMLog.LIZIZ("ImAvatarPreview", "onUploadAvatar");
        if (this.w != null && (c06sa = this.c) != null) {
            c06sa.x(10010, this.x);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final void initView() {
        if (this.u) {
            ImTextTitleBar imTextTitleBar = (ImTextTitleBar) this.j.getValue();
            imTextTitleBar.r.setTextSize(1, 15.0f);
            imTextTitleBar.r.setFontType("medium");
            imTextTitleBar.r.setAlpha(0.7f);
        }
    }

    public final void zV() {
        ((View) this.f10678m.getValue()).clearAnimation();
        ((ImImageView) this.f10678m.getValue()).setVisibility(8);
        ((View) this.n.getValue()).setVisibility(8);
        ((ImImageView) this.o.getValue()).setVisibility(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x020c  */
    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void initParams() {
        /*
            Method dump skipped, instructions count: 630
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.detail.ImAvatarPreviewFragment.initParams():void");
    }

    public final View _$_findCachedViewById(int i) {
        if (this.g == null) {
            this.g = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.g).get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.g.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        String str;
        C06SA c06sa;
        if (message == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleMsg ");
        sb.append(message);
        IMLog.LIZIZ("ImAvatarPreview", StringBuilderCache.release(sb));
        Object obj = message.obj;
        if (obj instanceof Exception) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Exception");
            IMLog.LIZLLL("ImAvatarPreview", "onAvatarUploadFailed error", (Throwable) obj);
            C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f114233, 0, 12);
        } else if (obj instanceof AvatarUri) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.AvatarUri");
            AvatarUri avatarUri = (AvatarUri) obj;
            if (!C0G0D.LIZIZ(avatarUri.getUrlList()).isEmpty()) {
                if (this.w == null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("file://");
                    sb2.append(this.x);
                    Uri uri = Uri.parse(StringBuilderCache.release(sb2));
                    Fresco.getImagePipeline().evictFromCache(uri);
                    ImFrescoHelper.LIZIZ((SimpleDraweeView) this.h.getValue(), uri.toString(), "ImAvatarPreviewFragment");
                }
                Conversation conversation = this.w;
                if (conversation != null) {
                    C1835430xko c1835430xko = C1838770xqC.LIZ;
                    List<String> urlList = avatarUri.getUrlList();
                    if (urlList != null) {
                        str = urlList.get(0);
                    } else {
                        str = null;
                    }
                    IRequestListener2<Conversation> iRequestListener2 = new IRequestListener2<Conversation>() { // from class: X.0xi9
                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onFailure(IMError iMError) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("onFailure: ");
                            sb3.append(iMError);
                            IMLog.i("ImAvatarPreview", StringBuilderCache.release(sb3));
                            C398470Fd4.LIZJ(this.a.getContext(), iMError, true);
                        }

                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onSuccess(Object obj2) {
                            String conversationId;
                            Conversation conversation2 = (Conversation) obj2;
                            IMLog.i("ImAvatarPreview", "updateGroupAvatarUrl onSuccess");
                            String value = RefreshFrom.CHANGE_AVATAR.getValue();
                            if (conversation2 != null) {
                                conversationId = conversation2.getConversationId();
                            } else {
                                conversationId = null;
                            }
                            EventBusWrapper.post(new C1830460xcn(value, conversationId, null));
                            C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f114236, 0, 12);
                        }

                        @Override // com.bytedance.im.core.client.callback.IRequestListener2
                        public final void onSuccessWithInfo(Conversation conversation2, IMError iMError) {
                            String conversationId;
                            Conversation conversation3 = conversation2;
                            IMLog.i("ImAvatarPreview", "updateGroupAvatarUrl onSuccess");
                            String value = RefreshFrom.CHANGE_AVATAR.getValue();
                            if (conversation3 != null) {
                                conversationId = conversation3.getConversationId();
                            } else {
                                conversationId = null;
                            }
                            EventBusWrapper.post(new C1830460xcn(value, conversationId, null));
                            C1833180xhB.LIZIZ(this.a.getContext(), iMError);
                            C1833180xhB.LIZ(conversation3, "change_group_profile_pic_success");
                        }
                    };
                    c1835430xko.getClass();
                    C1835430xko.LIZJ(conversation, str, null, iRequestListener2);
                } else {
                    this.r = avatarUri;
                }
            } else {
                C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f114233, 0, 12);
            }
        }
        if (this.w == null && (c06sa = this.c) != null) {
            c06sa.x(-9999, null);
        }
    }

    @Override // X.InterfaceC2201251Aym
    public final void onChooseAvatar(String str) {
        String str2;
        String conversationId;
        this.x = str;
        int i = this.z;
        if (i == 10018) {
            str2 = "camera";
        } else if (i == 10017) {
            str2 = "album";
        } else {
            str2 = null;
        }
        if (!TextUtils.equals(this.v, "chat_setting") && !TextUtils.equals(this.v, "chat_more_setting")) {
            Conversation conversation = this.w;
            if (conversation != null) {
                conversationId = conversation.getConversationId();
            } else {
                conversationId = null;
            }
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("conversation_id", conversationId);
            c1849320y7D.LJJIFFI("image_source", str2);
            C1866710yZG.LJFF("chat_logo_replace_submit", c1849320y7D.builder());
        } else {
            ChatProfileLogger.LIZ(this.w, str2, this.v);
        }
        if (!NetworkUtils.isNetworkAvailable(C1740710vI2.LIZJ())) {
            C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f114233, 0, 12);
            C06SA c06sa = this.c;
            if (c06sa != null) {
                c06sa.x(-9999, null);
                return;
            }
            return;
        }
        InterfaceC1833140xh7 interfaceC1833140xh7 = this.y;
        if (interfaceC1833140xh7 != null) {
            interfaceC1833140xh7.LJJIII(str);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onChooseAvatar ");
        sb.append(str);
        IMLog.LIZIZ("ImAvatarPreview", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [X.0xiR] */
    public ImAvatarPreviewFragment(C06SA c06sa, InterfaceC1834850xjs interfaceC1834850xjs) {
        super(c06sa, interfaceC1834850xjs);
        this.g = new LinkedHashMap();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS867S0100000_36(this, 455));
        this.j = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS867S0100000_36(this, 459));
        this.k = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS867S0100000_36(this, 452));
        this.l = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS867S0100000_36(this, 454));
        this.f10678m = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS867S0100000_36(this, 457));
        this.n = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS867S0100000_36(this, 458));
        this.o = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS867S0100000_36(this, 453));
        this.p = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS867S0100000_36(this, 456));
        this.s = 1.0f;
        this.D = new BaseRequestListener() { // from class: X.0xiR
            @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
            public final void onRequestSuccess(ImageRequest imageRequest, String str, boolean z) {
                super.onRequestSuccess(imageRequest, str, z);
                ImAvatarPreviewFragment imAvatarPreviewFragment = this.LIZ;
                imAvatarPreviewFragment.C = true;
                Task.call(new ACallableS414S0100000_27(imAvatarPreviewFragment, 19), Task.UI_THREAD_EXECUTOR);
            }

            @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
            public final void onRequestFailure(ImageRequest imageRequest, String str, Throwable th, boolean z) {
                super.onRequestFailure(imageRequest, str, th, z);
                Task.call(new ACallableS423S0100000_36(this.LIZ, 12), Task.UI_THREAD_EXECUTOR);
                IMLog.LIZJ("GroupAvatar internet loading failure");
            }

            @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
            public final void onRequestStart(ImageRequest imageRequest, Object obj, String str, boolean z) {
                super.onRequestStart(imageRequest, obj, str, z);
                Task.call(new ACallableS414S0100000_27(this.LIZ, 18), Task.UI_THREAD_EXECUTOR);
            }
        };
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        if (i == 10017 || i == 10018) {
            this.z = i;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActivityResult  ");
        sb.append(this.z);
        IMLog.LIZIZ("ImAvatarPreview", StringBuilderCache.release(sb));
        InterfaceC1833140xh7 interfaceC1833140xh7 = this.y;
        if (interfaceC1833140xh7 != null) {
            interfaceC1833140xh7.onActivityResult(i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }
}
