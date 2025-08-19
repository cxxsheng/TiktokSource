package com.minigame.merge.miniapp.game.announcement;

import X.C0JRY;
import X.C1783180wOX;
import X.C1808590x3W;
import X.C1808600x3X;
import X.C1808610x3Y;
import X.C491450J8y;
import X.InterfaceC1808640x3b;
import android.app.Activity;
import android.app.Application;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.byted.mgl.merge.base.api.internal.BaseInvCallerUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.ReqParamError;
import com.bytedance.bdp.bdpbase.ipc.BdpIPC;
import com.bytedance.bdp.bdpbase.ipc.IpcException;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.route.contextservice.RouterService;
import com.bytedance.minigame.merge.appbase.service.protocol.announcement.AnnouncementService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.business.aweme.AwemeMainIpcProvider;
import com.minigame.merge.miniapp.game.announcement.AncServiceImpl;
import com.minigame.merge.miniapp.game.announcement.p018enum.AncDialogStyle;
import com.minigame.merge.miniapp.game.announcement.p018enum.AncProtocolStyle;
import com.minigame.merge.miniapp.game.announcement.p018enum.AncType;
import com.minigame.merge.miniapp.game.announcement.ui.AncDialog;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS611S0200000_35;
import kotlin.jvm.internal.ALambdaS972S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes30.dex */
public final class AncServiceImpl extends AnnouncementService {
    public static final C1808590x3W Companion = new Object() { // from class: X.0x3W
    };
    public String a;
    public AnnouncementService.AncCallBack ancCallBack;
    public String b;
    public C1808600x3X c;
    public boolean d;
    public SharedPreferences e;
    public SharedPreferences f;
    public SharedPreferences g;
    public volatile boolean h;
    public volatile boolean i;
    public final LinkedList<C1808600x3X> linkedList;

    public final boolean getNeedRequestServer() {
        return this.h;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.announcement.AnnouncementService
    public boolean isFirstFrameReady() {
        return this.i;
    }

    public final SharedPreferences getCurrentUserVerifySp() {
        SharedPreferences sharedPreferences = this.g;
        if (sharedPreferences == null) {
            String str = null;
            if (0 == 0 || sharedPreferences == null) {
                Application applicationContext = getAppContext().getApplicationContext();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("anc_info_sp_verify_");
                String str2 = this.a;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("userId");
                } else {
                    str = str2;
                }
                sb.append(str);
                SharedPreferences sharedPreferencesLIZIZ = C0JRY.LIZIZ(applicationContext, StringBuilderCache.release(sb));
                this.g = sharedPreferencesLIZIZ;
                return sharedPreferencesLIZIZ;
            }
            return sharedPreferences;
        }
        return sharedPreferences;
    }

    public final SharedPreferences getGlobalGameSp() {
        SharedPreferences sharedPreferences = this.e;
        if (sharedPreferences == null) {
            String str = null;
            if (0 == 0 || sharedPreferences == null) {
                Application applicationContext = getAppContext().getApplicationContext();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("anc_info_sp_global_");
                String str2 = this.a;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("userId");
                } else {
                    str = str2;
                }
                sb.append(str);
                SharedPreferences sharedPreferencesLIZIZ = C0JRY.LIZIZ(applicationContext, StringBuilderCache.release(sb));
                this.e = sharedPreferencesLIZIZ;
                return sharedPreferencesLIZIZ;
            }
            return sharedPreferences;
        }
        return sharedPreferences;
    }

    public final SharedPreferences getCurrentGameSp() {
        SharedPreferences sharedPreferences = this.f;
        if (sharedPreferences == null) {
            String str = null;
            if (0 == 0 || sharedPreferences == null) {
                Application applicationContext = getAppContext().getApplicationContext();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("anc_info_sp_");
                String str2 = this.a;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("userId");
                    str2 = null;
                }
                sb.append(str2);
                sb.append('_');
                String str3 = this.b;
                if (str3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mpId");
                } else {
                    str = str3;
                }
                sb.append(str);
                SharedPreferences sharedPreferencesLIZIZ = C0JRY.LIZIZ(applicationContext, StringBuilderCache.release(sb));
                this.f = sharedPreferencesLIZIZ;
                return sharedPreferencesLIZIZ;
            }
            return sharedPreferences;
        }
        return sharedPreferences;
    }

    public final List<C1808600x3X> getLocalCacheData() {
        Map<String, ?> all;
        Set<Map.Entry<String, ?>> setEntrySet;
        SharedPreferences.Editor editorRemove;
        Map<String, ?> all2;
        Set<Map.Entry<String, ?>> setEntrySet2;
        SharedPreferences.Editor editorRemove2;
        ArrayList arrayList = new ArrayList();
        SharedPreferences globalGameSp = getGlobalGameSp();
        if (globalGameSp != null && (all2 = globalGameSp.getAll()) != null && (setEntrySet2 = all2.entrySet()) != null) {
            Iterator<T> it = setEntrySet2.iterator();
            while (it.hasNext()) {
                C1808600x3X c1808600x3XLIZJ = C1808610x3Y.LIZJ(globalGameSp.getString((String) ((Map.Entry) it.next()).getKey(), ""));
                if (c1808600x3XLIZJ != null) {
                    if (C1808610x3Y.LIZIZ(c1808600x3XLIZJ.LJIIIIZZ)) {
                        SharedPreferences.Editor editorEdit = globalGameSp.edit();
                        if (editorEdit != null && (editorRemove2 = editorEdit.remove(c1808600x3XLIZJ.LIZ)) != null) {
                            editorRemove2.apply();
                        }
                    } else {
                        arrayList.add(c1808600x3XLIZJ);
                    }
                }
            }
        }
        SharedPreferences currentGameSp = getCurrentGameSp();
        if (currentGameSp != null && (all = currentGameSp.getAll()) != null && (setEntrySet = all.entrySet()) != null) {
            Iterator<T> it2 = setEntrySet.iterator();
            while (it2.hasNext()) {
                C1808600x3X c1808600x3XLIZJ2 = C1808610x3Y.LIZJ(currentGameSp.getString((String) ((Map.Entry) it2.next()).getKey(), ""));
                if (c1808600x3XLIZJ2 != null) {
                    if (C1808610x3Y.LIZIZ(c1808600x3XLIZJ2.LJIIIIZZ)) {
                        SharedPreferences.Editor editorEdit2 = currentGameSp.edit();
                        if (editorEdit2 != null && (editorRemove = editorEdit2.remove(c1808600x3XLIZJ2.LIZ)) != null) {
                            editorRemove.apply();
                        }
                    } else {
                        arrayList.add(c1808600x3XLIZJ2);
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.minigame.merge.appbase.service.protocol.announcement.AnnouncementService
    public void loadAncInfo() {
        if (this.h) {
            String str = ((UserInfoManager) getAppContext().getService(UserInfoManager.class)).getHostClientUserInfo().LJI;
            if (str == null) {
                return;
            }
            this.a = str;
            String appId = getAppContext().getAppInfo().getAppId();
            if (appId == null) {
                return;
            }
            this.b = appId;
            String str2 = ProfileManager.VERSION;
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            String str3 = "";
            objectRef.element = "";
            SharedPreferences currentGameSp = getCurrentGameSp();
            if (currentGameSp != null) {
                String string = currentGameSp.getString("md5", "");
                T t2 = str3;
                if (string != null) {
                    t2 = string;
                }
                objectRef.element = t2;
            }
            BdpIPC mainBdpIPC = BaseInvCallerUtil.getIpcDelegate().getMainBdpIPC();
            Intrinsics.checkNotNullExpressionValue(mainBdpIPC, "getIpcDelegate().mainBdpIPC");
            IpcInterface ipcInterfaceCreate = mainBdpIPC.create(AwemeMainIpcProvider.class);
            Intrinsics.checkNotNullExpressionValue(ipcInterfaceCreate, "bdpIpc.create<AwemeMainI…der::class.java\n        )");
            try {
            } catch (IpcException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.ann3.anc51", "gser1d", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("skipRealNameAuth ipc exception:");
                sb.append(e.getMessage());
                BdpLogger.e("AncServiceImpl", StringBuilderCache.release(sb));
            }
            if (((AwemeMainIpcProvider) ipcInterfaceCreate).skipRealNameAuth()) {
                SharedPreferences currentUserVerifySp = getCurrentUserVerifySp();
                if (currentUserVerifySp != null) {
                    String string2 = currentUserVerifySp.getString("agree_skip_real_name_auth", ProfileManager.VERSION);
                    if (string2 != null) {
                        str2 = string2;
                    }
                }
            } else {
                str2 = "0";
            }
            C1783180wOX c1783180wOX = new C1783180wOX(getAppContext());
            String md5 = (String) objectRef.element;
            Intrinsics.checkNotNullParameter(md5, "md5");
            Chain announcement = c1783180wOX.getAnnouncement(md5, str2);
            announcement.runOnIO();
            Chain map = announcement.map(new ALambdaS611S0200000_35(this, (AncServiceImpl) objectRef, (Ref.ObjectRef<String>) 26));
            map.runOnMain();
            map.map(new ALambdaS972S0100000_35(this, 35)).start();
            this.h = false;
            return;
        }
        showAnnouncementDialog();
    }

    public final synchronized void showAnnouncementDialog() {
        FragmentActivity fragmentActivity;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutString;
        SharedPreferences.Editor editorEdit2;
        SharedPreferences.Editor editorPutString2;
        if (this.linkedList.isEmpty()) {
            return;
        }
        final C1808600x3X c1808600x3XPeek = this.linkedList.peek();
        if (c1808600x3XPeek == null) {
            return;
        }
        String str = c1808600x3XPeek.LIZ;
        C1808600x3X c1808600x3X = this.c;
        String str2 = null;
        if (c1808600x3X != null) {
            str2 = c1808600x3X.LIZ;
        }
        if (Intrinsics.areEqual(str, str2)) {
            return;
        }
        if (c1808600x3XPeek.LJIIL == 1 && !this.i) {
            return;
        }
        this.c = c1808600x3XPeek;
        AncDialogStyle ancDialogStyle = AncDialogStyle.NORMAL;
        int i = c1808600x3XPeek.LIZIZ;
        if (i != AncType.PRIVACY_GLOBAL.getType() && i != AncType.PRIVACY.getType() && i != AncType.SKIP_REAL_NAME_AUTH.getType()) {
            if (i != AncType.NOR_GLOBAL.getType() && i != AncType.NOR.getType() && (i == AncType.INTERCEPT_GLOBAL.getType() || i == AncType.INTERCEPT.getType())) {
                ancDialogStyle = AncDialogStyle.INTERCEPT;
            }
        } else {
            ancDialogStyle = AncDialogStyle.PRIVACY;
        }
        Activity currentActivity = getAppContext().getCurrentActivity();
        if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null) {
            new AncDialog(getAppContext(), fragmentActivity, ancDialogStyle, c1808600x3XPeek, new InterfaceC1808640x3b() { // from class: X.0x3T
                @Override // X.InterfaceC1808640x3b
                public final void clickConfirmBtn() {
                }

                @Override // X.InterfaceC1808640x3b
                public final void LIZ() {
                    boolean zIsInHostStack;
                    ActivityC489520J1n activityC489520J1n;
                    this.linkedList.clear();
                    boolean zLIZJ = C0J1Y.LIZJ(1);
                    Activity currentActivity2 = this.getAppContext().getCurrentActivity();
                    if ((currentActivity2 instanceof ActivityC489520J1n) && (activityC489520J1n = (ActivityC489520J1n) currentActivity2) != null) {
                        zIsInHostStack = activityC489520J1n.isInHostStack();
                    } else {
                        zIsInHostStack = false;
                    }
                    C0J1Y.LIZ(this.getAppContext().getCurrentActivity(), zLIZJ, C0J1Y.LIZLLL(1), zIsInHostStack, null);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v6, types: [X.0wOY] */
                @Override // X.InterfaceC1808640x3b
                public final void LIZIZ() throws ReqParamError {
                    SharedPreferences.Editor editorEdit3;
                    SharedPreferences.Editor editorPutString3;
                    if (c1808600x3XPeek.LIZIZ == AncType.SKIP_REAL_NAME_AUTH.getType()) {
                        SharedPreferences currentUserVerifySp = this.getCurrentUserVerifySp();
                        if (currentUserVerifySp != null && (editorEdit3 = currentUserVerifySp.edit()) != null && (editorPutString3 = editorEdit3.putString("agree_skip_real_name_auth", "0")) != null) {
                            editorPutString3.apply();
                            return;
                        }
                        return;
                    }
                    new C1783180wOX(this.getAppContext()).LIZ(c1808600x3XPeek.LIZ, new InterfaceC1783200wOZ<Boolean>() { // from class: X.0wOY
                        @Override // X.InterfaceC1783200wOZ
                        public final /* bridge */ /* synthetic */ void result(Boolean bool) {
                        }
                    });
                }

                @Override // X.InterfaceC1808640x3b
                public final void LIZLLL() {
                    if (!StringsKt__StringsJVMKt.startsWith$default(c1808600x3XPeek.LJII, "https://", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(c1808600x3XPeek.LJII, "http://", false, 2, null)) {
                        RouterService routerService = (RouterService) this.getAppContext().getService(RouterService.class);
                        String host = Uri.parse(c1808600x3XPeek.LJII).getHost();
                        boolean zEquals = TextUtils.equals("microapp", host);
                        boolean zEquals2 = TextUtils.equals("microgame", host);
                        if (zEquals || zEquals2) {
                            routerService.openMiniApp(new RouterService.OpenMiniAppEntity(c1808600x3XPeek.LJII, zEquals2, false, false, 0));
                            return;
                        }
                        return;
                    }
                    this.openUrl(c1808600x3XPeek.LJII);
                }

                @Override // X.InterfaceC1808640x3b
                public final void LJ() {
                    AnnouncementService.AncCallBack ancCallBack;
                    AnnouncementService.AncCallBack ancCallBack2;
                    boolean z = false;
                    if (this.linkedList.isEmpty()) {
                        AncServiceImpl ancServiceImpl = this;
                        C1808600x3X ancInfo = c1808600x3XPeek;
                        Intrinsics.checkNotNullExpressionValue(ancInfo, "ancInfo");
                        if (ancServiceImpl.needCallDismissCallBack(ancInfo) && (ancCallBack2 = this.ancCallBack) != null) {
                            if (c1808600x3XPeek.LJIIJJI == 1) {
                                z = true;
                            }
                            ancCallBack2.onDismiss(z);
                            return;
                        }
                        return;
                    }
                    this.linkedList.removeFirst();
                    AncServiceImpl ancServiceImpl2 = this;
                    C1808600x3X ancInfo2 = c1808600x3XPeek;
                    Intrinsics.checkNotNullExpressionValue(ancInfo2, "ancInfo");
                    if (ancServiceImpl2.needCallDismissCallBack(ancInfo2) && (ancCallBack = this.ancCallBack) != null) {
                        if (c1808600x3XPeek.LJIIJJI == 1) {
                            z = true;
                        }
                        ancCallBack.onDismiss(z);
                    }
                    this.showAnnouncementDialog();
                }

                @Override // X.InterfaceC1808640x3b
                public final void LIZJ(AncProtocolStyle style) {
                    Intrinsics.checkNotNullParameter(style, "style");
                    this.openUrl(style.getProtocolUri());
                }
            }).show(fragmentActivity);
            if (this.d) {
                AnnouncementService.AncCallBack ancCallBack = this.ancCallBack;
                if (ancCallBack != null) {
                    ancCallBack.onShow();
                }
                this.d = false;
            }
            if (c1808600x3XPeek.LIZIZ == AncType.NOR_GLOBAL.getType()) {
                c1808600x3XPeek.LIZJ--;
                SharedPreferences globalGameSp = getGlobalGameSp();
                if (globalGameSp != null && (editorEdit2 = globalGameSp.edit()) != null && (editorPutString2 = editorEdit2.putString(c1808600x3XPeek.LIZ, c1808600x3XPeek.LIZ())) != null) {
                    editorPutString2.apply();
                }
            }
            if (c1808600x3XPeek.LIZIZ == AncType.NOR.getType()) {
                c1808600x3XPeek.LIZJ--;
                SharedPreferences currentGameSp = getCurrentGameSp();
                if (currentGameSp != null && (editorEdit = currentGameSp.edit()) != null && (editorPutString = editorEdit.putString(c1808600x3XPeek.LIZ, c1808600x3XPeek.LIZ())) != null) {
                    editorPutString.apply();
                }
            }
        }
    }

    public final void setNeedRequestServer(boolean z) {
        this.h = z;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.announcement.AnnouncementService
    public void setAncCallBack(AnnouncementService.AncCallBack ancCallBack) {
        Intrinsics.checkNotNullParameter(ancCallBack, "ancCallBack");
        this.ancCallBack = ancCallBack;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.announcement.AnnouncementService
    public void setFirstFrameReady(boolean z) {
        this.i = z;
        if (this.i) {
            loadAncInfo();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AncServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.linkedList = new LinkedList<>();
        this.d = true;
        this.h = true;
    }

    public final boolean isPrivacyOrInterceptType(C1808600x3X c1808600x3X) {
        if (c1808600x3X.LIZIZ != AncType.PRIVACY_GLOBAL.getType() && c1808600x3X.LIZIZ != AncType.PRIVACY.getType() && c1808600x3X.LIZIZ != AncType.INTERCEPT.getType() && c1808600x3X.LIZIZ != AncType.INTERCEPT_GLOBAL.getType() && c1808600x3X.LIZIZ != AncType.SKIP_REAL_NAME_AUTH.getType()) {
            return false;
        }
        return true;
    }

    public final boolean needCallDismissCallBack(C1808600x3X c1808600x3X) {
        boolean z = true;
        if (this.linkedList.isEmpty()) {
            if (c1808600x3X.LJIIL != 2) {
                return false;
            }
            return true;
        }
        Iterator<C1808600x3X> it = this.linkedList.iterator();
        while (it.hasNext()) {
            if (it.next().LJIIL == 2) {
                z = false;
            }
        }
        return z;
    }

    public final void openUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String strEncode = Uri.encode(url);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(HostAppInfoUtil.getInstance().getHostString(1008, "sslocal"));
        sb.append("://webview?url=");
        sb.append(strEncode);
        String strRelease = StringBuilderCache.release(sb);
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        C491450J8y.LJIIIZ(getAppContext(), currentActivity, strRelease, null);
    }

    public final void replaceFrequency(C1808600x3X c1808600x3X, List<C1808600x3X> list) {
        for (C1808600x3X c1808600x3X2 : list) {
            if (Intrinsics.areEqual(c1808600x3X.LIZ, c1808600x3X2.LIZ)) {
                c1808600x3X.LIZJ = c1808600x3X2.LIZJ;
            }
        }
    }
}
