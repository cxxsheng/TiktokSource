package com.lynx.component.svg.parser;

import org.xml.sax.SAXException;

/* loaded from: classes48.dex */
public class SVGParseException extends SAXException {
    public SVGParseException(String str) {
        super(str);
    }

    public SVGParseException(String str, Exception exc) {
        super(str, exc);
    }
}
