package com.bytedance.ies.ugc.classroom_host_impl;

import X.C1HMY;
import com.bytedance.classroom.hostapi.IHostService;
import com.bytedance.classroom.hostapi.business.IHostAccount;
import com.bytedance.classroom.hostapi.business.IHostHomework;
import com.bytedance.classroom.hostapi.business.IHostMessage;
import com.bytedance.classroom.hostapi.foundation.IHostApp;
import com.bytedance.classroom.hostapi.foundation.IHostDownloader;
import com.bytedance.classroom.hostapi.foundation.IHostExecutors;
import com.bytedance.classroom.hostapi.foundation.IHostNetwork;
import com.bytedance.classroom.hostapi.foundation.IHostPad;
import com.bytedance.classroom.hostapi.foundation.IHostRouter;
import com.bytedance.classroom.hostapi.foundation.IHostStorage;
import com.bytedance.classroom.hostapi.foundation.IHostUI;
import com.bytedance.classroom.hostapi.platform.IHostALog;
import com.bytedance.classroom.hostapi.platform.IHostAppLog;
import com.bytedance.classroom.hostapi.platform.IHostExperiments;
import com.bytedance.classroom.hostapi.platform.IHostFilePicker;
import com.bytedance.classroom.hostapi.platform.IHostMonitor;
import com.bytedance.classroom.hostapi.platform.IHostPlayer;
import com.bytedance.classroom.hostapi.platform.IHostSettings;
import com.bytedance.ies.ugc.classroom_host_impl.business.ClassroomHostAccount;
import com.bytedance.ies.ugc.classroom_host_impl.business.ClassroomHostHomework;
import com.bytedance.ies.ugc.classroom_host_impl.business.ClassroomHostMessage;
import com.bytedance.ies.ugc.classroom_host_impl.foundation.ClassroomHostApp;
import com.bytedance.ies.ugc.classroom_host_impl.foundation.ClassroomHostDownloader;
import com.bytedance.ies.ugc.classroom_host_impl.foundation.ClassroomHostExecutors;
import com.bytedance.ies.ugc.classroom_host_impl.foundation.ClassroomHostPad;
import com.bytedance.ies.ugc.classroom_host_impl.foundation.ClassroomHostStorage;
import com.bytedance.ies.ugc.classroom_host_impl.foundation.ClassroomHostUI;
import com.bytedance.ies.ugc.classroom_host_impl.foundation.network.ClassroomHostNetwork;
import com.bytedance.ies.ugc.classroom_host_impl.foundation.router.ClassroomHostRouter;
import com.bytedance.ies.ugc.classroom_host_impl.platform.ClassroomHostALog;
import com.bytedance.ies.ugc.classroom_host_impl.platform.ClassroomHostAction;
import com.bytedance.ies.ugc.classroom_host_impl.platform.ClassroomHostAppLog;
import com.bytedance.ies.ugc.classroom_host_impl.platform.ClassroomHostExperiments;
import com.bytedance.ies.ugc.classroom_host_impl.platform.ClassroomHostFilePicker;
import com.bytedance.ies.ugc.classroom_host_impl.platform.ClassroomHostMonitor;
import com.bytedance.ies.ugc.classroom_host_impl.platform.ClassroomHostPlayer;
import com.bytedance.ies.ugc.classroom_host_impl.platform.ClassroomHostSettings;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;

/* loaded from: classes48.dex */
public final class ClassroomHostServiceImpl implements IHostService {
    public final Lazy app$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(78));
    public final Lazy account$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(70));
    public final Lazy network$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(142));
    public final Lazy executors$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(239));
    public final Lazy message$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(ReportExperiment.MASK_REPORT));
    public final Lazy storage$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(79));
    public final Lazy action$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(64));
    public final Lazy experiments$delegate = LazyKt__LazyJVMKt.lazy((AnonymousClass2) new Function0<ClassroomHostExperiments>() { // from class: com.bytedance.ies.ugc.classroom_host_impl.ClassroomHostServiceImpl.experiments.2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ClassroomHostExperiments invoke() {
            return new ClassroomHostExperiments();
        }
    });
    public final Lazy appLog$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(92));
    public final Lazy aLog$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(52));
    public final Lazy monitor$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(123));
    public final Lazy settings$delegate = LazyKt__LazyJVMKt.lazy((C2428802) new Function0<ClassroomHostSettings>() { // from class: com.bytedance.ies.ugc.classroom_host_impl.ClassroomHostServiceImpl.settings.2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ClassroomHostSettings invoke() {
            return new ClassroomHostSettings();
        }
    });
    public final Lazy router$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(65));
    public final Lazy player$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(71));
    public final Lazy pad$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(263));
    public final Lazy fileSelector$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(28));
    public final Lazy homework$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(29));
    public final Lazy ui$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(53));
    public final Lazy downloader$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(27));

    @Override // com.bytedance.classroom.hostapi.IHostService
    public IHostALog aLog() {
        return getALog();
    }

    @Override // com.bytedance.classroom.hostapi.IHostService
    public C1HMY action() {
        return getAction();
    }

    @Override // com.bytedance.classroom.hostapi.IHostService
    public IHostApp app() {
        return getApp();
    }

    @Override // com.bytedance.classroom.hostapi.IHostService
    public IHostAppLog appLog() {
        return getAppLog();
    }

    @Override // com.bytedance.classroom.hostapi.IHostService
    public IHostDownloader downloader() {
        return getDownloader();
    }

    @Override // com.bytedance.classroom.hostapi.IHostService
    public IHostExecutors executors() {
        return getExecutors();
    }

    @Override // com.bytedance.classroom.hostapi.IHostService
    public IHostExperiments experiments() {
        return getExperiments();
    }

    @Override // com.bytedance.classroom.hostapi.IHostService
    public IHostFilePicker fileSelector() {
        return getFileSelector();
    }

    @Override // com.bytedance.classroom.hostapi.IHostService
    public IHostHomework homework() {
        return getHomework();
    }

    @Override // com.bytedance.classroom.hostapi.IHostService
    public IHostMessage message() {
        return getMessage();
    }

    @Override // com.bytedance.classroom.hostapi.IHostService
    public IHostMonitor monitor() {
        return getMonitor();
    }

    @Override // com.bytedance.classroom.hostapi.IHostService
    public IHostNetwork network() {
        return getNetwork();
    }

    @Override // com.bytedance.classroom.hostapi.IHostService
    public IHostPad pad() {
        return getPad();
    }

    @Override // com.bytedance.classroom.hostapi.IHostService
    public IHostPlayer player() {
        return getPlayer();
    }

    @Override // com.bytedance.classroom.hostapi.IHostService
    public IHostRouter router() {
        return getRouter();
    }

    @Override // com.bytedance.classroom.hostapi.IHostService
    public IHostSettings settings() {
        return getSettings();
    }

    @Override // com.bytedance.classroom.hostapi.IHostService
    public IHostStorage storage() {
        return getStorage();
    }

    @Override // com.bytedance.classroom.hostapi.IHostService
    public IHostUI ui() {
        return getUi();
    }

    @Override // com.bytedance.classroom.hostapi.IHostService
    public IHostAccount user() {
        return getAccount();
    }

    private final ClassroomHostALog getALog() {
        return (ClassroomHostALog) this.aLog$delegate.getValue();
    }

    private final ClassroomHostAccount getAccount() {
        return (ClassroomHostAccount) this.account$delegate.getValue();
    }

    private final ClassroomHostAction getAction() {
        return (ClassroomHostAction) this.action$delegate.getValue();
    }

    private final ClassroomHostApp getApp() {
        return (ClassroomHostApp) this.app$delegate.getValue();
    }

    private final ClassroomHostAppLog getAppLog() {
        return (ClassroomHostAppLog) this.appLog$delegate.getValue();
    }

    private final ClassroomHostDownloader getDownloader() {
        return (ClassroomHostDownloader) this.downloader$delegate.getValue();
    }

    private final ClassroomHostExecutors getExecutors() {
        return (ClassroomHostExecutors) this.executors$delegate.getValue();
    }

    private final ClassroomHostExperiments getExperiments() {
        return (ClassroomHostExperiments) this.experiments$delegate.getValue();
    }

    private final ClassroomHostFilePicker getFileSelector() {
        return (ClassroomHostFilePicker) this.fileSelector$delegate.getValue();
    }

    private final ClassroomHostHomework getHomework() {
        return (ClassroomHostHomework) this.homework$delegate.getValue();
    }

    private final ClassroomHostMessage getMessage() {
        return (ClassroomHostMessage) this.message$delegate.getValue();
    }

    private final ClassroomHostMonitor getMonitor() {
        return (ClassroomHostMonitor) this.monitor$delegate.getValue();
    }

    private final ClassroomHostNetwork getNetwork() {
        return (ClassroomHostNetwork) this.network$delegate.getValue();
    }

    private final ClassroomHostPad getPad() {
        return (ClassroomHostPad) this.pad$delegate.getValue();
    }

    private final ClassroomHostPlayer getPlayer() {
        return (ClassroomHostPlayer) this.player$delegate.getValue();
    }

    private final ClassroomHostRouter getRouter() {
        return (ClassroomHostRouter) this.router$delegate.getValue();
    }

    private final ClassroomHostSettings getSettings() {
        return (ClassroomHostSettings) this.settings$delegate.getValue();
    }

    private final ClassroomHostStorage getStorage() {
        return (ClassroomHostStorage) this.storage$delegate.getValue();
    }

    private final ClassroomHostUI getUi() {
        return (ClassroomHostUI) this.ui$delegate.getValue();
    }
}
