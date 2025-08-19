package com.bytedance.bdp.serviceapi.hostimpl.file;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface BdpDocumentService extends IBdpService {

    public interface IReaderViewWrapper {
        View getReaderView();

        void openBook(String str);

        void release();

        void setHeaderView(View view);

        void setListener(ReaderListener readerListener);
    }

    /* loaded from: classes5.dex */
    public interface ReaderListener {
        public static final Companion Companion = Companion.$$INSTANCE;

        public static final class Companion {
            public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        }

        void onError(int i, Bundle bundle);

        void onInfo(int i, Bundle bundle);

        void onReport(String str, JSONObject jSONObject);
    }

    void createReaderView(Context context, Function1<? super IReaderViewWrapper, Unit> function1, Function1<? super String, Unit> function12);
}
