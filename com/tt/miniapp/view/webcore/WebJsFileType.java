package com.tt.miniapp.view.webcore;

/* loaded from: classes4.dex */
public abstract class WebJsFileType {

    public static final class Html extends WebJsFileType {
        public static final Html INSTANCE = new Html();
    }

    public static final class IndustrySdk extends WebJsFileType {
        public static final IndustrySdk INSTANCE = new IndustrySdk();
    }

    public static final class MsgPort extends WebJsFileType {
        public static final MsgPort INSTANCE = new MsgPort();
    }

    public static final class PageFrame extends WebJsFileType {
        public static final PageFrame INSTANCE = new PageFrame();
    }

    public static final class PathFrame extends WebJsFileType {
        public static final PathFrame INSTANCE = new PathFrame();
    }
}
