package com.ss.android.ugc.aweme.openplatform.api.service;

import X.C0LIE;
import X.C0LIX;
import X.C0LIZ;
import X.C0LJS;
import X.C0LKA;
import X.C1521440paN;
import X.C2250731CwO;
import X.C544980LIv;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener;
import com.ss.android.ugc.aweme.openplatform.api.model.AuthJsbType;
import com.ss.android.ugc.aweme.openplatform.api.model.ThirdShareParams;
import com.ss.android.ugc.aweme.openplatform.serviceimpl.OpenPlatformServiceImpl;
import com.ss.android.ugc.aweme.openplatform.serviceimpl.SharePublishServiceExtension;
import com.ss.android.ugc.aweme.openplatform.share.OpenPlatformPublishCallback;
import com.ss.android.ugc.aweme.openplatform.share.OpenPlatformVideoAnchorPublishCallback;
import com.ss.android.ugc.aweme.opensdk.share.ui.DYShareResultPopDialog;
import com.ss.android.ugc.aweme.web.jsbridge.AuthClickCallBackWeb;
import com.ss.ugc.aweme.VideoShareInfoStruct;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes5.dex */
public interface IOpenplatformService {
    public static final Companion LIZ = Companion.$$INSTANCE;

    void LIZ();

    void LIZIZ(FragmentActivity fragmentActivity, Intent intent);

    OpenPlatformVideoAnchorPublishCallback LIZJ();

    SharePublishServiceExtension LIZLLL();

    void LJ(String str, String str2, int i, C0LIZ c0liz);

    void LJFF(String str, C544980LIv c544980LIv);

    void LJI(FragmentActivity fragmentActivity, C0LKA c0lka, C0LIX c0lix);

    Map<String, BaseStatefulMethod.Provider> LJII();

    OpenPlatformPublishCallback LJIIIIZZ();

    void LJIIIZ(Activity activity);

    boolean LJIIJ();

    void LJIIJJI(Context context, Bundle bundle, AuthClickCallBackWeb authClickCallBackWeb);

    @Deprecated(message = "该分享限制从工具线读取，建议直接从相册Service的getAlbumImportConfig()获取")
    int LJIIL();

    void LJIILIIL(VideoShareInfoStruct videoShareInfoStruct, C0LIE c0lie);

    void LJIILJJIL(Activity activity, ShareContext shareContext);

    List<Class<? extends IDLXBridgeMethod>> LJIILL();

    C1521440paN LJIILLIIL();

    DYShareResultPopDialog LJIIZILJ(Activity activity, ThirdShareParams thirdShareParams);

    @Deprecated(message = "该分享限制从工具线读取，建议直接从相册Service的getAlbumImportConfig()获取")
    int LJIJ();

    void LJIJI(FragmentActivity fragmentActivity, C0LJS c0ljs, C0LIX c0lix);

    Map<String, BaseCommonJavaMethod> LJIJJ(IESJsBridge iESJsBridge);

    void LJIJJLI(C2250731CwO c2250731CwO, Function3<? super Integer, ? super String, ? super String, Unit> function3);

    boolean LJIL(String str);

    boolean LJJ(Activity activity);

    void LJJI(FragmentActivity fragmentActivity, Bundle bundle);

    List<IBridgeMethod> LJJIFFI(ContextProviderFactory contextProviderFactory);

    void LJJII(Activity activity, ShareContext shareContext);

    boolean getAuthorizeInfo(String str, String str2, boolean z);

    void joinGroup(boolean z, String str, String str2, String str3, boolean z2, Function3<? super Integer, ? super String, ? super String, Unit> function3);

    void openLoadingAuthDialog(Bundle bundle, IAuthHalfResponseListener iAuthHalfResponseListener, FragmentActivity fragmentActivity, AuthJsbType authJsbType);

    boolean saveAuthorizeInfo(String str, String str2, boolean z);

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final IOpenplatformService getInstance() {
            return OpenPlatformServiceImpl.LJJIII();
        }
    }
}
